package com.vnu.trak_in.leave.service;

import com.vnu.trak_in.leave.DayOff;
import com.vnu.trak_in.leave.entity.Day;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class EducationalLeaveCalculator {
    public Day startRemainingDays(LocalDate eodDate, Integer contractDuration) {
        if (contractDuration >= 12) {
            return DayOff.EDUCATIONAL_LEAVE_FOR_TWELVE_MONTHS;
        }
        return new Day((float) contractDuration * 10 /12);
    }

    public Day refreshRemainingDays(LocalDate eodDate, Day remainingDays) {
        LocalDate twelveMonthsLater = eodDate.plusMonths(12);
        if (twelveMonthsLater.isAfter(eodDate)) {
            return Day.zero();
        }
        return remainingDays;
    }
}
