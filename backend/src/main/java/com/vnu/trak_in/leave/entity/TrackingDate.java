package com.vnu.trak_in.leave.entity;

import com.vnu.trak_in.exception.DomainException;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

@Embeddable
public class TrackingDate {
    @Temporal(TemporalType.DATE)
    @Column(nullable = false)
    private LocalDate fromDate;

    @Temporal(TemporalType.DATE)
    @Column(nullable = false)
    private LocalDate toDate;

    public TrackingDate(LocalDate fromDate, LocalDate toDate) {
        Objects.requireNonNull(fromDate);
        Objects.requireNonNull(toDate);
        if (fromDate.isAfter(toDate)) {
            throw new DomainException("From date can't be before to date.");
        }
        this.fromDate = fromDate;
        this.toDate = toDate;
    }

    public TrackingDate() {

    }

    public LocalDate getFromDate() {
        return fromDate;
    }

    public LocalDate getToDate() {
        return toDate;
    }
}
