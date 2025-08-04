package com.vnu.trak_in.leave.usecase;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.transaction.annotation.Transactional;

import com.github.javafaker.Faker;
import com.vnu.trak_in.AbstractIntegrationTestCase;
import com.vnu.trak_in.agency.model.Agency;
import com.vnu.trak_in.agency.repository.AgencyRepository;
import com.vnu.trak_in.builder.AgencyBuilder;
import com.vnu.trak_in.builder.ManagerBuilder;
import com.vnu.trak_in.builder.VoluntaryBuilder;
import com.vnu.trak_in.exception.EntityNotFoundException;
import com.vnu.trak_in.leave.entity.LeaveType;
import com.vnu.trak_in.leave.usecase.initvoluntaryleave.Command;
import com.vnu.trak_in.leave.usecase.initvoluntaryleave.Handler;
import com.vnu.trak_in.user.entity.Manager;
import com.vnu.trak_in.user.entity.Voluntary;
import com.vnu.trak_in.user.repository.ManagerRepository;
import com.vnu.trak_in.user.repository.VoluntaryRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import static org.junit.jupiter.api.Assertions.*;

public class InitLeaveHandlerTest extends AbstractIntegrationTestCase {
    @Autowired
    private Handler handler;

    private final Faker faker = new Faker();

    @Autowired
    private VoluntaryRepository voluntaryRepository;

    @Autowired
    private ManagerRepository managerRepository;
    @Autowired
    private AgencyRepository agencyRepository;

    @Test
    public void givenNotExistentVoluntary_whenHandling_thenThrowException() {
        assertThrows(EntityNotFoundException.class, () -> {
            this.handler.handle(new Command(15));
        });
    }

    @Test
    public void givenVoluntary_whenHandling_thenRemainingLeaveBuilt() {
        Integer identificationNumber = this.faker.number().randomDigit();
        Agency agency = this.loadAgencyFixture(AgencyBuilder.instance());
        Manager manager = ManagerBuilder.getInstance().withHostAgency(agency.getName()).build();
        this.managerRepository.save(manager);
        Voluntary voluntary = VoluntaryBuilder.instance()
                .withId(13)
                .withManager(manager)
                .withHostAgency(agency)
                .withIdentificationNumber(identificationNumber)
                .build();
        this.voluntaryRepository.save(voluntary);

        this.handler.handle(new Command(identificationNumber));

        voluntary = this.voluntaryRepository.findByIdentificationNumber(identificationNumber).orElseThrow();

        assertTrue(voluntary.findRemainingLeave(LeaveType.ANNUAL_LEAVE).isPresent());
        assertTrue(voluntary.findRemainingLeave(LeaveType.EDUCATIONAL_LEAVE).isPresent());
        assertTrue(voluntary.findRemainingLeave(LeaveType.NON_CERTIFIED_SICK_LEAVE).isPresent());
        assertTrue(voluntary.findRemainingLeave(LeaveType.CERTIFIED_SICK_LEAVE).isPresent());
    }
}
