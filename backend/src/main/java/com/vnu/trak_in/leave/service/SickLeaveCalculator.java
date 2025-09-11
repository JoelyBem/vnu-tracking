package com.vnu.trak_in.leave.service;

import com.vnu.trak_in.leave.DayOff;
import com.vnu.trak_in.leave.entity.Day;

import java.time.LocalDate;

public class SickLeaveCalculator {
    public static Day remainingDaysForCertifiedForAGivenDuration(Integer contractDuration) {
        if (contractDuration >= 12) {
            return DayOff.CERTIFIED_SICK_LEAVE;
        }
        return new Day(contractDuration * DayOff.CERTIFIED_SICK_LEAVE.toFloat() / 12);
    }

    public static Day recalculateForExistingContract(LocalDate eodDate, Day remainingDays) {
        LocalDate twelveMonthsLater = eodDate.plusMonths(12);
        LocalDate today = LocalDate.now();
        if (twelveMonthsLater.isBefore(today)) {
            return DayOff.CERTIFIED_SICK_LEAVE;
        }
        return remainingDays;
    }
}
