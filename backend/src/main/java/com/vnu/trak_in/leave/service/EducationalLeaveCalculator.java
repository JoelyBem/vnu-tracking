package com.vnu.trak_in.leave.service;

import com.vnu.trak_in.leave.DayOff;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

import static com.vnu.trak_in.leave.service.Utils.roundOffLeaveDays;

@Service
public class EducationalLeaveCalculator {
    public Float startRemainingDays(LocalDate eodDate, Integer contractDuration) {
        if (contractDuration >= 12) {
            return DayOff.EDUCATIONAL_LEAVE_FOR_TWELVE_MONTHS;
        }
        return roundOffLeaveDays((float) contractDuration * 10 /12);
    }

    public Float refreshRemainingDays(LocalDate eodDate, Float remainingDays) {
        LocalDate twelveMonthsLater = eodDate.plusMonths(12);
        if (twelveMonthsLater.isAfter(eodDate)) {
            return 0F;
        }
        return remainingDays;
    }
}
