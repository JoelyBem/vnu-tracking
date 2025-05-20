package com.vnu.trak_in.leave.service;

import com.vnu.trak_in.leave.entity.RemainingLeave;
import com.vnu.trak_in.user.entity.Voluntary;
import org.springframework.stereotype.Service;

@Service
public class LeaveFactory {
    private final AnnualLeaveCalculator annualLeaveCalculator;

    public LeaveFactory(AnnualLeaveCalculator annualLeaveCalculator) {
        this.annualLeaveCalculator = annualLeaveCalculator;
    }

    public RemainingLeave makeRemainingAnnualLeave(Voluntary voluntary) {
        return RemainingLeave.annual(voluntary, annualLeaveCalculator.remainingDaysOffUntilToday(voluntary.getContract().getEodDate()));
    }
}