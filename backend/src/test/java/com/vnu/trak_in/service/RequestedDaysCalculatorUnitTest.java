package com.vnu.trak_in.service;


import com.vnu.trak_in.exception.DomainException;
import com.vnu.trak_in.leave.entity.Day;
import com.vnu.trak_in.leave.service.RequestedDaysCalculator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

@ExtendWith(MockitoExtension.class)
public class RequestedDaysCalculatorUnitTest {
    @InjectMocks
    private RequestedDaysCalculator calculator;

    @Test
    public void whenCalculate_withEndDateBeforeStarting_thenThrowException() {
        LocalDate startingDate = LocalDate.of(2025, 1, 5);
        LocalDate endingDate = LocalDate.of(2025, 1, 3);
        Assertions.assertThrows(DomainException.class, () -> this.calculator.calculate(startingDate, endingDate, false));
    }

    @Test
    public void whenCalculate_withHalfDayAndStartingDateDifferentThanEnding_thenThrowException() {
        LocalDate startingDate = LocalDate.of(2025, 1, 5);
        LocalDate endingDate = LocalDate.of(2025, 1, 3);
        Assertions.assertThrows(DomainException.class, () -> this.calculator.calculate(startingDate, endingDate, true));
    }

    @Test
    public void whenCalculate_withNoWeekEnd_thenReturnExactDays() {
        LocalDate startingDate = LocalDate.of(2025, 8, 4);
        LocalDate endingDate = LocalDate.of(2025, 8, 5);

        Day requestedDay = this.calculator.calculate(startingDate, endingDate, false);
        Assertions.assertTrue((new Day(2, 0)).equalsTo(requestedDay));
    }

    @Test
    public void whenCalculate_withWeekEnd_thenReturnExactDays() {
        LocalDate startingDate = LocalDate.of(2025, 8, 7);
        LocalDate endingDate = LocalDate.of(2025, 8, 13);

        Day requestedDay = this.calculator.calculate(startingDate, endingDate, false);
        Assertions.assertTrue((new Day(5, 0)).equalsTo(requestedDay));
    }

    @Test
    public void whenCalculate_withWeekEndAsStartingDate_thenReturnExactDays() {
        LocalDate startingDate = LocalDate.of(2025, 8, 9);
        LocalDate endingDate = LocalDate.of(2025, 8, 13);

        Day requestedDay = this.calculator.calculate(startingDate, endingDate, false);
        Assertions.assertTrue((new Day(3, 0)).equalsTo(requestedDay));
    }
}
