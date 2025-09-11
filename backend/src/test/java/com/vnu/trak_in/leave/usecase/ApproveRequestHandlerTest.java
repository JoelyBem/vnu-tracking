package com.vnu.trak_in.leave.usecase;

import com.vnu.trak_in.AbstractIntegrationTestCase;
import com.vnu.trak_in.agency.model.Agency;
import com.vnu.trak_in.builder.AgencyBuilder;
import com.vnu.trak_in.builder.LeaveRequestBuilder;
import com.vnu.trak_in.builder.ManagerBuilder;
import com.vnu.trak_in.builder.VoluntaryBuilder;
import com.vnu.trak_in.exception.DomainException;
import com.vnu.trak_in.exception.EntityNotFoundException;
import com.vnu.trak_in.exception.NotEnoughLeaveBalanceException;
import com.vnu.trak_in.leave.entity.*;
import com.vnu.trak_in.leave.repository.LeaveRepository;
import com.vnu.trak_in.leave.usecase.approve.Command;
import com.vnu.trak_in.leave.usecase.approve.Handler;
import com.vnu.trak_in.user.entity.Manager;
import com.vnu.trak_in.user.entity.Voluntary;
import com.vnu.trak_in.user.repository.VoluntaryRepository;
import jakarta.persistence.EntityManager;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class ApproveRequestHandlerTest extends AbstractIntegrationTestCase {
    @Autowired
    private VoluntaryRepository repository;
    @Autowired
    private Handler handler;
    @Autowired
    private LeaveRepository requestRepository;
    @Autowired
    private EntityManager em;

    @Test
    public void whenHandling_thenRemainingLeaveUpdates() {
        Agency agency = this.loadAgencyFixture(AgencyBuilder.instance());
        Integer managerId = 20;
        Manager manager = this.loadManagerFixture(ManagerBuilder.instance().withId(managerId).withHostAgency(agency));
        Integer id = 15;
        this.loadVoluntaryFixture(VoluntaryBuilder.instance()
                .withId(id)
                .withManager(manager)
                .withHostAgency(agency)
                .withEodDate(LocalDate.now().minusMonths(15))
                .withRemainingLeave(RemainingLeave.annual("ANNUAL", new Day(12)))
                .withLeaveRequest(LeaveRequestBuilder.instance().annual().pending().build())
        );

        Voluntary v = this.voluntaryRepository.getById(id);
        List<Request> annuals = v.getRequestedLeaves(LeaveType.ANNUAL_LEAVE);
        Integer requestId = annuals.getFirst().getId();
        Optional<Request> r = this.requestRepository.findById(requestId);

        this.handler.handle(new Command(requestId, managerId));

        Optional<Request> request = this.requestRepository.findById(requestId);

        Assertions.assertTrue(request.isPresent());
        Assertions.assertEquals(Status.APPROVED, request.get().getStatus());
    }

    @Test
    public void givenWrongManager_whenHanding_thenThrowException() {
        Agency agency = this.loadAgencyFixture(AgencyBuilder.instance());
        Integer managerId = 20;
        Manager manager = this.loadManagerFixture(ManagerBuilder.instance().withHostAgency(agency));
        Manager manager1 = this.loadManagerFixture(ManagerBuilder.instance().withId(managerId).withHostAgency(agency));
        Integer id = 15;
        this.loadVoluntaryFixture(VoluntaryBuilder.instance()
                .withId(id)
                .withManager(manager)
                .withHostAgency(agency)
                .withEodDate(LocalDate.now().minusMonths(15))
                .withRemainingLeave(RemainingLeave.annual("ANNUAL", new Day(12)))
                .withLeaveRequest(LeaveRequestBuilder.instance().annual().pending().build()));

        Voluntary v = this.voluntaryRepository.getById(id);
        List<Request> annuals = v.getRequestedLeaves(LeaveType.ANNUAL_LEAVE);
        Integer requestId = annuals.getFirst().getId();

        Assertions.assertThrows(DomainException.class, () -> this.handler.handle(new Command(requestId, managerId)));
    }

    @Test
    public void givenNotEnoughBalance_whenHandling_thenThrowException() {
        Agency agency = this.loadAgencyFixture(AgencyBuilder.instance());
        Integer managerId = 20;
        Manager manager = this.loadManagerFixture(ManagerBuilder.instance().withId(managerId).withHostAgency(agency));
        Integer id = 15;
        this.loadVoluntaryFixture(VoluntaryBuilder.instance()
                .withId(id)
                .withManager(manager)
                .withHostAgency(agency)
                .withEodDate(LocalDate.now().minusMonths(15))
                .withRemainingLeave(RemainingLeave.annual("ANNUAL", new Day(5)))
                .withLeaveRequest(LeaveRequestBuilder.instance().annual().withDay(new Day(4)).pending().build())
                .withLeaveRequest(LeaveRequestBuilder.instance().annual().withDay(new Day(3)).withTrackingDate(LocalDate.now().plusMonths(1), LocalDate.now().plusMonths(2)).pending().build())
        );

        Voluntary v = this.voluntaryRepository.getById(id);
        List<Request> annuals = v.getRequestedLeaves(LeaveType.ANNUAL_LEAVE);
        Integer requestId = annuals.getFirst().getId();
        Integer secondRequest = annuals.get(1).getId();

        this.handler.handle(new Command(requestId, managerId));
        Assertions.assertThrows(NotEnoughLeaveBalanceException.class, () -> this.handler.handle(new Command(secondRequest, managerId)));
    }
}
