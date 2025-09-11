package com.vnu.trak_in.leave.usecase.requestAnnualDaysOff;

import com.vnu.trak_in.exception.DomainException;

import java.time.LocalDate;

public class Command {
    private final String voluntaryName;
    private final LocalDate startingDate;
    private final LocalDate endingDate;
    private final boolean halfDay;

    public Command(String voluntaryName, LocalDate startingDate, LocalDate endingDate, boolean halfDay) {
        this.voluntaryName = voluntaryName;
        this.startingDate = startingDate;
        if (halfDay && startingDate.equals(endingDate)) {
            throw new DomainException("Starting date and ending date should be the same if you request half day.");
        }
        this.halfDay = halfDay;
        this.endingDate = endingDate;
    }

    public String getVoluntaryName() {
        return voluntaryName;
    }

    public LocalDate getStartingDate() {
        return startingDate;
    }

    public LocalDate getEndingDate() {
        return endingDate;
    }

    public boolean isHalfDay() {
        return halfDay;
    }
}
