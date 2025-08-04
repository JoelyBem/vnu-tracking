package com.vnu.trak_in.leave.service;

import com.vnu.trak_in.leave.DayOff;
import com.vnu.trak_in.leave.entity.RemainingDay;

import java.time.LocalDate;

public class SickLeaveCalculator {
    public static RemainingDay remainingDaysForCertifiedForAGivenDuration(Integer contractDuration) {
        if (contractDuration >= 12) {
            return DayOff.CERTIFIED_SICK_LEAVE;
        }
        return new RemainingDay(contractDuration * DayOff.CERTIFIED_SICK_LEAVE.toFloat() / 12);
    }

    public static RemainingDay recalculateForExistingContract(LocalDate eodDate, RemainingDay remainingDays) {
        LocalDate twelveMonthsLater = eodDate.plusMonths(12);
        LocalDate today = LocalDate.now();
        if (twelveMonthsLater.isBefore(today)) {
            return DayOff.CERTIFIED_SICK_LEAVE;
        }
        return remainingDays;
    }
}
