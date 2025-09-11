package com.vnu.trak_in.leave.service;

import com.vnu.trak_in.exception.DomainException;
import com.vnu.trak_in.leave.entity.Day;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;

@Service
public class RequestedDaysCalculator {
    public Day calculate(LocalDate startingDate, LocalDate endingDate, boolean halfDay) {
        if (startingDate.isAfter(endingDate)) {
            throw new DomainException("Starting date should be before ending date.");
        }
        if (halfDay && !startingDate.equals(endingDate)) {
            throw new DomainException("Starting date and ending date should be the same if half day is requested.");
        }

        if (halfDay) {
            return new Day(0, 5);
        }

        long daysCount = startingDate.datesUntil(endingDate).count() + 1;
        return new Day(daysCount - this.getWeekendsCount(startingDate, endingDate), 0);
    }

    private long getWeekendsCount(LocalDate startingDate, LocalDate endingDate) {
        List<DayOfWeek> weekEnds = List.of(DayOfWeek.SATURDAY, DayOfWeek.SUNDAY);

        return startingDate.datesUntil(endingDate)
                .filter(day -> weekEnds.contains(day.getDayOfWeek()))
                .count();
    }
}
