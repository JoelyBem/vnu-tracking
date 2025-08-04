package com.vnu.trak_in.leave.service;

import com.vnu.trak_in.exception.DomainException;
import com.vnu.trak_in.leave.DayOff;
import com.vnu.trak_in.leave.entity.RemainingDay;
import com.vnu.trak_in.leave.entity.RemainingLeave;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service("annual_leave_calculator")
public class AnnualLeaveCalculator {
    private RemainingDay dayOffOfStartingMonthFromStartDate(LocalDate eodDate) {
        if (eodDate.getDayOfMonth() == 1) {
            return DayOff.ANNUAL_LEAVE_PER_MONTH;
        }
        if (eodDate.getDayOfMonth() < 16) {
            return DayOff.ANNUAL_LEAVE_BETWEEN_SECOND_AND_SIXTEEN;
        }
        return DayOff.ANNUAL_LEAVE_AFTER_SIXTEEN;
    }

    /**
     * This method calculates the number of days off of an user based on the starting date and the remaining day offs he still has.
     * <p>
     * If the starting date and the current date is equals in terms of month and year, then don't need to return anything.
     * If not, then calculate the remaining days off based on how many month he is there until today.
     * @param eodDate Starting date
     * @return Float which is the remaining day off until today
     */
    public RemainingDay remainingDaysOffUntilToday(LocalDate eodDate) {
        RemainingDay firstMonthDaysOff = this.dayOffOfStartingMonthFromStartDate(eodDate);
        LocalDate today = LocalDate.now();
        if (eodDate.isAfter(today)) {
            throw new DomainException("Starting date should be before today.");
        }
        if (today.getMonth() == eodDate.getMonth() && today.getYear() == eodDate.getYear()) {
            return firstMonthDaysOff;
        }
        int yearDiff = today.getYear() - eodDate.getYear();
        Integer monthDiff = today.getMonth().getValue() + (12 - eodDate.getMonth().getValue()) + (12 * (yearDiff - 1));
        float result = monthDiff * DayOff.ANNUAL_LEAVE_PER_MONTH.toFloat() + firstMonthDaysOff.toFloat();

        return new RemainingDay(result);
    }

    public RemainingDay allocateMonthlyDaysOff(RemainingDay remaining) {
        float expected = remaining.toFloat() + DayOff.ANNUAL_LEAVE_PER_MONTH.toFloat();
        if (expected > DayOff.MAX_ANNUAL_LEAVE_ACCUMULATION.toFloat()) {
            return DayOff.MAX_ADVANCE_ON_LEAVE;
        }
        return new RemainingDay(expected);
    }
}
