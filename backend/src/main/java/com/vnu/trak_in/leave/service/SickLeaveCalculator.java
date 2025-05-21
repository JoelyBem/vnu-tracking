package com.vnu.trak_in.leave.service;

import com.vnu.trak_in.leave.DayOff;
import com.vnu.trak_in.leave.entity.RemainingLeave;

import java.time.LocalDate;

public class SickLeaveCalculator {
    public static Float remainingDaysForCertifiedForAGivenDuration(Integer contractDuration) {
        if (contractDuration >= 12) {
            return DayOff.CERTIFIED_SICK_LEAVE;
        }
        return contractDuration * DayOff.CERTIFIED_SICK_LEAVE / 12;
    }

    public static Float recalculateForExistingContract(LocalDate eodDate, Float remainingDays) {
        LocalDate twelveMonthsLater = eodDate.plusMonths(12);
        LocalDate today = LocalDate.now();
        if (twelveMonthsLater.isBefore(today)) {
            return DayOff.CERTIFIED_SICK_LEAVE;
        }
        return remainingDays;
    }
}
