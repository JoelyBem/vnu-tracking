package com.vnu.trak_in.leave.service;

import com.vnu.trak_in.leave.entity.RemainingLeave;
import com.vnu.trak_in.user.entity.Voluntary;
import org.springframework.stereotype.Service;

@Service
public class LeaveFactory {
    private final AnnualLeaveCalculator annualLeaveCalculator;
    private final EducationalLeaveCalculator educationalLeaveCalculator;

    public LeaveFactory(AnnualLeaveCalculator annualLeaveCalculator, EducationalLeaveCalculator educationalLeaveCalculator) {
        this.annualLeaveCalculator = annualLeaveCalculator;
        this.educationalLeaveCalculator = educationalLeaveCalculator;
    }

    public RemainingLeave makeRemainingAnnualLeave(Voluntary voluntary) {
        return RemainingLeave.annual(voluntary, annualLeaveCalculator.remainingDaysOffUntilToday(voluntary.getContract().getEodDate()));
    }

    public RemainingLeave makeRemainingEducationalLeave(Voluntary voluntary) {
        return RemainingLeave.educational(voluntary, educationalLeaveCalculator.startRemainingDays(voluntary.getContract().getEodDate(), voluntary.getContract().getContractDuration()));
    }
}