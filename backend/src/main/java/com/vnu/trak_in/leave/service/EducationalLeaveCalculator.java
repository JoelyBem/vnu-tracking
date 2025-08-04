package com.vnu.trak_in.leave.service;

import com.vnu.trak_in.leave.DayOff;
import com.vnu.trak_in.leave.entity.RemainingDay;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class EducationalLeaveCalculator {
    public RemainingDay startRemainingDays(LocalDate eodDate, Integer contractDuration) {
        if (contractDuration >= 12) {
            return DayOff.EDUCATIONAL_LEAVE_FOR_TWELVE_MONTHS;
        }
        return new RemainingDay((float) contractDuration * 10 /12);
    }

    public RemainingDay refreshRemainingDays(LocalDate eodDate, RemainingDay remainingDays) {
        LocalDate twelveMonthsLater = eodDate.plusMonths(12);
        if (twelveMonthsLater.isAfter(eodDate)) {
            return RemainingDay.zero();
        }
        return remainingDays;
    }
}
