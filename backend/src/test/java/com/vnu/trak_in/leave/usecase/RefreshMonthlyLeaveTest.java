package com.vnu.trak_in.leave.usecase;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import com.github.javafaker.Faker;
import com.vnu.trak_in.AbstractIntegrationTestCase;
import com.vnu.trak_in.agency.model.Agency;
import com.vnu.trak_in.builder.AgencyBuilder;
import com.vnu.trak_in.builder.ManagerBuilder;
import com.vnu.trak_in.builder.VoluntaryBuilder;
import com.vnu.trak_in.exception.DomainException;
import com.vnu.trak_in.leave.DayOff;
import com.vnu.trak_in.leave.entity.LeaveType;
import com.vnu.trak_in.leave.entity.RemainingLeave;
import com.vnu.trak_in.leave.usecase.refreshMonthlyLeaves.Handler;
import com.vnu.trak_in.user.entity.Manager;
import com.vnu.trak_in.user.entity.Voluntary;

public class RefreshMonthlyLeaveTest extends AbstractIntegrationTestCase {
    private final Faker faker = new Faker();

    @Autowired
    private Handler handler;

    @Test
    public void whenHandlingNotInitializedVoluntaries_thenThrowException() {
        Agency agency = this.agencyRepository.save(AgencyBuilder.instance().build());
        Manager manager = this.loadManagerFixture(ManagerBuilder.instance().withHostAgency(agency));
        Integer identification1 = 22;
        Voluntary voluntary1 = VoluntaryBuilder.instance()
                .withId(19)
                .withManager(manager)
                .withHostAgency(agency)
                .withIdentificationNumber(identification1).build();
        this.voluntaryRepository.save(voluntary1);

        assertThrows(DomainException.class, () -> {
            this.handler.handle();
        });
    }

    @Test
    public void whenHandling_thenAnnualRemainingLeaveUpdated() {
        Agency agency = AgencyBuilder.instance().build();
        agency = this.agencyRepository.save(agency);
        Manager manager = this.loadManagerFixture(ManagerBuilder.instance().withHostAgency(agency));
        Integer identification = 26;
        Voluntary voluntary1 = VoluntaryBuilder.instance()
                .withId(15)
                .withManager(manager)
                .withHostAgency(agency)
                .withIdentificationNumber(identification).build();
        Float initialRemainingDays = 2F;
        voluntary1.addRemainingLeave(RemainingLeave.annual(voluntary1, initialRemainingDays));
        voluntary1.addRemainingLeave(RemainingLeave.educational(voluntary1, initialRemainingDays));
        voluntary1.addRemainingLeave(RemainingLeave.certifiedSick(voluntary1));
        this.voluntaryRepository.save(voluntary1);

        this.handler.handle();

        Voluntary v = this.voluntaryRepository.findByIdentificationNumber(identification).orElse(null);
        assertNotNull(v);
        assertEquals(initialRemainingDays + DayOff.ANNUAL_LEAVE_PER_MONTH, v.getRemainingLeave(LeaveType.ANNUAL_LEAVE).getRemainingDays());
    }

    @Test
    public void whenHandling_thenEducationalRemainingLeaveUpdated() {
        Agency agency = AgencyBuilder.instance().build();
        agency = this.agencyRepository.save(agency);
        Manager manager = this.loadManagerFixture(ManagerBuilder.instance().withHostAgency(agency));
        Integer identification = 26;
        Voluntary voluntary1 = VoluntaryBuilder.instance()
                .withId(15)
                .withManager(manager)
                .withHostAgency(agency)
                .withEodDate(LocalDate.now().minusMonths(15))
                .withIdentificationNumber(identification).build();
        Float initialRemainingDays = 2F;
        voluntary1.addRemainingLeave(RemainingLeave.annual(voluntary1, initialRemainingDays));
        voluntary1.addRemainingLeave(RemainingLeave.educational(voluntary1, initialRemainingDays));
        voluntary1.addRemainingLeave(RemainingLeave.certifiedSick(voluntary1));
        this.voluntaryRepository.save(voluntary1);

        this.handler.handle();

        Voluntary v = this.voluntaryRepository.findByIdentificationNumber(identification).orElse(null);
        assertNotNull(v);
        assertEquals(0, v.getRemainingLeave(LeaveType.EDUCATIONAL_LEAVE).getRemainingDays());
    }

    @Test
    public void whenHandling_thenCertifiedSickRemainingLeaveUpdated() {
        Agency agency = AgencyBuilder.instance().build();
        agency = this.agencyRepository.save(agency);
        Manager manager = this.loadManagerFixture(ManagerBuilder.instance().withHostAgency(agency));
        Integer identification = 26;
        Voluntary voluntary1 = VoluntaryBuilder.instance()
                .withId(15)
                .withEodDate(LocalDate.now().minusMonths(13))
                .withManager(manager)
                .withHostAgency(agency)
                .withEodDate(LocalDate.now().minusMonths(15))
                .withIdentificationNumber(identification).build();
        Float initialRemainingDays = 2F;
        RemainingLeave sickLeave = RemainingLeave.certifiedSick(voluntary1);
        sickLeave.changeRemainingDays(15F);
        voluntary1.addRemainingLeave(RemainingLeave.annual(voluntary1, initialRemainingDays));
        voluntary1.addRemainingLeave(RemainingLeave.educational(voluntary1, initialRemainingDays));
        voluntary1.addRemainingLeave(sickLeave);
        this.voluntaryRepository.save(voluntary1);

        this.handler.handle();

        Voluntary v = this.voluntaryRepository.findByIdentificationNumber(identification).orElse(null);
        assertNotNull(v);
        assertEquals(30, v.getRemainingLeave(LeaveType.CERTIFIED_SICK_LEAVE).getRemainingDays());
    }
}
