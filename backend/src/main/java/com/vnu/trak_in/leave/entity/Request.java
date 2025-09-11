package com.vnu.trak_in.leave.entity;

import com.vnu.trak_in.user.entity.Voluntary;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity(name = "requested_leave")
@Table(name = "requested_leaves")
public class Request {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "voluntary_id", nullable = false)
    private Voluntary voluntary;

    @Convert(converter = LeaveTypeConverter.class)
    @Column(nullable = false)
    private LeaveType type;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "intPart", column = @Column(name = "requested_days_int_part")),
            @AttributeOverride(name = "decimalPart", column = @Column(name = "requested_days_decimal_part"))
    })
    @Column(nullable = false)
    private Day requestedDays;

    @Embedded
    private TrackingDate requestedDate;

    @Convert(converter = StatusConverter.class)
    @Column(nullable = false)
    private Status status;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(nullable = false)
    private LocalDateTime requestedOn;

    public Request(LeaveType type, Day requestedDays, LocalDate startingDate, LocalDate endingDate) {
        this.requestedOn = LocalDateTime.now();
        this.type = type;
        this.requestedDays = requestedDays;
        this.requestedDate = new TrackingDate(startingDate, endingDate);
        this.status = Status.PENDING;
    }

    public Request() {
    }

    public void setVoluntary(Voluntary voluntary) {
        this.voluntary = voluntary;
    }

    public LeaveType getType() {
        return type;
    }

    public Status getStatus() {
        return status;
    }

    public Day getRequestedDays() {
        return requestedDays;
    }

    public TrackingDate getRequestedDate() {
        return requestedDate;
    }

    public LocalDateTime getRequestedOn() {
        return requestedOn;
    }

    public Voluntary getVoluntary() {
        return voluntary;
    }

    public void approve() {
        if (Status.APPROVED.isGreaterThan(this.status)) {
            this.status = Status.APPROVED;
        }
    }

    public Integer getId() {
        return this.id;
    }
}
