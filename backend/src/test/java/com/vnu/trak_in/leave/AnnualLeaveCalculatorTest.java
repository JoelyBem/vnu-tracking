package com.vnu.trak_in.leave;

import com.vnu.trak_in.leave.entity.RemainingDay;
import com.vnu.trak_in.leave.service.AnnualLeaveCalculator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertTrue;


class AnnualLeaveCalculatorTest {
    private AnnualLeaveCalculator calculator;

    @Test
    public void givenFirstDayDate_whenCalculateRemainingDaysOff_willReturnCompleteDayOff() {
        LocalDate today = LocalDate.now();
        LocalDate firstDayOfMonth = today.withDayOfMonth(1);
        RemainingDay remaining = this.calculator.remainingDaysOffUntilToday(firstDayOfMonth);

        assertTrue(DayOff.ANNUAL_LEAVE_PER_MONTH.equalsTo(remaining));
    }

    @Test
    public void givenFirstDayDateOfPreviousMonth_whenCalculateRemainingDaysOff_willReturnCompleteDayOffPerfMonthMultiplyByTwo() {
        LocalDate today = LocalDate.now();
        LocalDate firstDayOfPreviousMonth = today.withDayOfMonth(1).withMonth(today.getMonthValue() - 1);
        RemainingDay remainingDays = this.calculator.remainingDaysOffUntilToday(firstDayOfPreviousMonth);
        RemainingDay expected = new RemainingDay(2*2.5f);

        assertTrue(expected.equalsTo(remainingDays));
    }

    @Test
    public void givenFirstDayDateOfPreviousYear_whenCalculateRemainingDaysOff_willReturnCompleteDayOffPerfMonthMultiplyByThirteen() {
        LocalDate today = LocalDate.now();
        LocalDate firstDayOfPreviousMonth = today.withDayOfMonth(1).withYear(today.getYear() - 1);
        RemainingDay remainingDays = this.calculator.remainingDaysOffUntilToday(firstDayOfPreviousMonth);
        RemainingDay expected = new RemainingDay(13 * 2.5f);

        assertTrue(expected.equalsTo(remainingDays));
    }

    @Test
    public void givenFifteenthDayDateOfPrevious_whenCalculateRemainingDaysOff_willReturnCompleteDayOffPlusTwo() {
        LocalDate today = LocalDate.now();
        LocalDate firstDayOfMonth = today.withDayOfMonth(15).withMonth(today.getMonthValue() - 1);
        RemainingDay remainingDays = this.calculator.remainingDaysOffUntilToday(firstDayOfMonth);
        RemainingDay expected = new RemainingDay(2f + 2.5f);

        assertTrue(expected.equalsTo(remainingDays));
    }

    @Test
    public void givenSeventeenthDayDateOfPrevious_whenCalculateRemainingDaysOff_willReturnCompleteDayOffPlusOne() {
        LocalDate today = LocalDate.now();
        LocalDate firstDayOfMonth = today.withDayOfMonth(17).withMonth(today.getMonthValue() - 1);
        RemainingDay remainingDays = this.calculator.remainingDaysOffUntilToday(firstDayOfMonth);
        RemainingDay expected = new RemainingDay(2.5f + 1);

        assertTrue(expected.equalsTo(remainingDays));
    }

    @BeforeEach
    public void setUp() {
        this.calculator = new AnnualLeaveCalculator();
    }
}
