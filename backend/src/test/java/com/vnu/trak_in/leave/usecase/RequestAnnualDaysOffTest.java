package com.vnu.trak_in.leave.usecase;

import com.vnu.trak_in.AbstractIntegrationTestCase;
import com.vnu.trak_in.agency.model.Agency;
import com.vnu.trak_in.builder.AgencyBuilder;
import com.vnu.trak_in.builder.ManagerBuilder;
import com.vnu.trak_in.builder.VoluntaryBuilder;
import com.vnu.trak_in.exception.DomainException;
import com.vnu.trak_in.leave.entity.*;
import com.vnu.trak_in.leave.usecase.requestAnnualDaysOff.Command;
import com.vnu.trak_in.leave.usecase.requestAnnualDaysOff.Handler;
import com.vnu.trak_in.user.entity.Manager;
import com.vnu.trak_in.user.entity.Voluntary;
import com.vnu.trak_in.user.repository.VoluntaryRepository;
import jakarta.persistence.EntityExistsException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class RequestAnnualDaysOffTest extends AbstractIntegrationTestCase {
    @Autowired
    private Handler handler;
    @Autowired
    private VoluntaryRepository repository;

    @Test
    public void whenHandling_withInvalidRequestedDays_thenThrowException() {
        Agency agency = this.loadAgencyFixture(AgencyBuilder.instance());
        Manager manager = this.loadManagerFixture(ManagerBuilder.instance().withHostAgency(agency));
        String username = "voluntary";
        this.loadVoluntaryFixture(
                VoluntaryBuilder
                        .instance()
                        .withHostAgency(agency)
                        .withManager(manager)
                        .withUsername(username)
                        .withRemainingLeave(RemainingLeave.annual("ANNUAL", new Day(2.0F)))
        );

        LocalDate startingDate = LocalDate.of(2025, 3, 1);
        LocalDate endingDate = LocalDate.of(2025, 3, 5);
        assertThrows(DomainException.class, () -> this.handler.handle(new Command(username, startingDate, endingDate, true)));
    }

    @Test
    public void whenHandling_withValidRequestedDays_thenRequestedLeavesUpdated() {
        Agency agency = this.loadAgencyFixture(AgencyBuilder.instance());
        Manager manager = this.loadManagerFixture(ManagerBuilder.instance().withHostAgency(agency));
        String username = "voluntary";
        this.loadVoluntaryFixture(
                VoluntaryBuilder
                        .instance()
                        .withHostAgency(agency)
                        .withManager(manager)
                        .withUsername(username)
                        .withRemainingLeave(RemainingLeave.annual("ANNUAL", new Day(5.0F)))
        );


        LocalDate starting = LocalDate.of(2025, 3, 3);
        LocalDate ending = LocalDate.of(2025, 3, 5);

        this.handler.handle(new Command(username, starting, ending, false));

        Voluntary voluntary = this.repository.findByUsername(username).orElseThrow(EntityExistsException::new);
        List<Request> requests = voluntary.getRequestedLeaves(LeaveType.ANNUAL_LEAVE);
        assertEquals(1, requests.size());
        Request request = requests.getFirst();
        assertEquals(Status.PENDING, request.getStatus());
    }
}
