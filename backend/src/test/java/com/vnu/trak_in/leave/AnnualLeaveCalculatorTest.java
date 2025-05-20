package com.vnu.trak_in.leave;

import com.vnu.trak_in.leave.service.AnnualLeaveCalculator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;


class AnnualLeaveCalculatorTest {
    private AnnualLeaveCalculator calculator;

    @Test
    public void givenFirstDayDate_whenCalculateRemainingDaysOff_willReturnCompleteDayOff() {
        LocalDate today = LocalDate.now();
        LocalDate firstDayOfMonth = today.withDayOfMonth(1);
        Float remainingDays = this.calculator.remainingDaysOffUntilToday(firstDayOfMonth);

        assertEquals(DayOff.ANNUAL_LEAVE_PER_MONTH, remainingDays);
    }

    @Test
    public void givenFirstDayDateOfPreviousMonth_whenCalculateRemainingDaysOff_willReturnCompleteDayOffPerfMonthMultiplyByTwo() {
        LocalDate today = LocalDate.now();
        LocalDate firstDayOfPreviousMonth = today.withDayOfMonth(1).withMonth(today.getMonthValue() - 1);
        Float remainingDays = this.calculator.remainingDaysOffUntilToday(firstDayOfPreviousMonth);

        assertEquals(DayOff.ANNUAL_LEAVE_PER_MONTH * 2, remainingDays);
    }

    @Test
    public void givenFirstDayDateOfPreviousYear_whenCalculateRemainingDaysOff_willReturnCompleteDayOffPerfMonthMultiplyByThirteen() {
        LocalDate today = LocalDate.now();
        LocalDate firstDayOfPreviousMonth = today.withDayOfMonth(1).withYear(today.getYear() - 1);
        Float remainingDays = this.calculator.remainingDaysOffUntilToday(firstDayOfPreviousMonth);

        assertEquals(DayOff.ANNUAL_LEAVE_PER_MONTH * 13, remainingDays);
    }

    @Test
    public void givenFifteenthDayDateOfPrevious_whenCalculateRemainingDaysOff_willReturnCompleteDayOffPlusTwo() {
        LocalDate today = LocalDate.now();
        LocalDate firstDayOfMonth = today.withDayOfMonth(15).withMonth(today.getMonthValue() - 1);
        Float remainingDays = this.calculator.remainingDaysOffUntilToday(firstDayOfMonth);

        assertEquals(DayOff.ANNUAL_LEAVE_PER_MONTH + DayOff.ANNUAL_LEAVE_BETWEEN_SECOND_AND_SIXTEEN, remainingDays);
    }

    @Test
    public void givenSeventeenthDayDateOfPrevious_whenCalculateRemainingDaysOff_willReturnCompleteDayOffPlusOne() {
        LocalDate today = LocalDate.now();
        LocalDate firstDayOfMonth = today.withDayOfMonth(17).withMonth(today.getMonthValue() - 1);
        Float remainingDays = this.calculator.remainingDaysOffUntilToday(firstDayOfMonth);

        assertEquals(DayOff.ANNUAL_LEAVE_PER_MONTH + DayOff.ANNUAL_LEAVE_AFTER_SIXTEEN, remainingDays);
    }

    @BeforeEach
    public void setUp() {
        this.calculator = new AnnualLeaveCalculator();
    }
}
