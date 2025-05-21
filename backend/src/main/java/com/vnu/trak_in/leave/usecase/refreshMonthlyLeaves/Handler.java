package com.vnu.trak_in.leave.usecase.refreshMonthlyLeaves;

import com.vnu.trak_in.leave.entity.LeaveType;
import com.vnu.trak_in.leave.entity.RemainingLeave;
import com.vnu.trak_in.leave.service.AnnualLeaveCalculator;
import com.vnu.trak_in.leave.service.EducationalLeaveCalculator;
import com.vnu.trak_in.leave.service.SickLeaveCalculator;
import com.vnu.trak_in.user.entity.Voluntary;
import com.vnu.trak_in.user.repository.VoluntaryRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service("monthlyLeaveAllocation")
public class Handler {
    private final VoluntaryRepository repository;
    private final AnnualLeaveCalculator annualLeaveCalculator;
    private final EducationalLeaveCalculator educationalLeaveCalculator;

    public Handler(VoluntaryRepository repository, AnnualLeaveCalculator annualLeaveCalculator, EducationalLeaveCalculator educationalLeaveCalculator) {
        this.repository = repository;
        this.annualLeaveCalculator = annualLeaveCalculator;
        this.educationalLeaveCalculator = educationalLeaveCalculator;
    }

    @Transactional
    public void handle() {
        List<Voluntary> voluntaries = this.repository.findAllByEnabled(true);
        for (Voluntary voluntary: voluntaries) {
            this.handleOne(voluntary);
        }
    }

    private void handleOne(Voluntary voluntary) {
        this.refreshAnnualLeave(voluntary);
        this.refreshEducationalLeave(voluntary);
        this.refreshCertifiedSickLeave(voluntary);

        this.repository.save(voluntary);
    }

    private void refreshAnnualLeave(Voluntary voluntary) {
        RemainingLeave annual = voluntary.getRemainingLeave(LeaveType.ANNUAL_LEAVE);
        annual.changeRemainingDays(this.annualLeaveCalculator.allocateMonthlyDaysOff(annual.getRemainingDays()));
    }

    private void refreshEducationalLeave(Voluntary voluntary) {
        RemainingLeave educational = voluntary.getRemainingLeave(LeaveType.EDUCATIONAL_LEAVE);
        educational.changeRemainingDays(this.educationalLeaveCalculator.refreshRemainingDays(voluntary.getContract().getEodDate(), educational.getRemainingDays()));
    }

    private void refreshCertifiedSickLeave(Voluntary voluntary) {
        RemainingLeave sick = voluntary.getRemainingLeave(LeaveType.CERTIFIED_SICK_LEAVE);
        sick.changeRemainingDays(SickLeaveCalculator.recalculateForExistingContract(voluntary.getContract().getEodDate(), sick.getRemainingDays()));
    }
}
