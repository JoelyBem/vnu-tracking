package com.vnu.trak_in.leave.entity;

import com.vnu.trak_in.leave.DayOff;
import com.vnu.trak_in.leave.service.SickLeaveCalculator;
import com.vnu.trak_in.user.entity.Sex;
import com.vnu.trak_in.user.entity.Voluntary;
import jakarta.persistence.*;

import java.util.Objects;

@Entity(name = "remaining_leave")
@Table(name = "remaining_leaves", uniqueConstraints = @UniqueConstraint(name = "uq_remaining_leave", columnNames = {"type", "voluntary_id"}))
public class RemainingLeave {
    @Id
    private String id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "voluntary_id", nullable = false)
    private Voluntary voluntary;

    @Convert(converter = LeaveTypeConverter.class)
    @Column(nullable = false)
    private LeaveType type;

    @Column(name = "remaining_days", nullable = false)
    private Float remainingDays;


    private RemainingLeave(Voluntary user, LeaveType type, Float remainingDays) {
        this.id = type.getCode() + "_" + user.getId().toString();
        this.type = type;
        this.remainingDays = remainingDays;
    }

    public RemainingLeave() {
    }

    public static RemainingLeave annual(Voluntary voluntary, Float remainingDays) {
        return new RemainingLeave(voluntary, LeaveType.ANNUAL_LEAVE, remainingDays);
    }

    public static RemainingLeave educational(Voluntary voluntary, Float remainingDays) {
        return new RemainingLeave(voluntary, LeaveType.EDUCATIONAL_LEAVE, remainingDays);
    }

    public static RemainingLeave nonCertifiedSick(Voluntary voluntary) {
        return new RemainingLeave(voluntary, LeaveType.NON_CERTIFIED_SICK_LEAVE, DayOff.NON_CERTIFIED_SICK_LEAVES);
    }

    public static RemainingLeave certifiedSick(Voluntary voluntary) {
        return new RemainingLeave(voluntary, LeaveType.CERTIFIED_SICK_LEAVE, SickLeaveCalculator.remainingDaysForCertifiedForAGivenDuration(voluntary.getContract().getContractDuration()));
    }

    public Float getRemainingDays() {
        return this.remainingDays;
    }

    public LeaveType getType() {
        return this.type;
    }

    public void setVoluntary(Voluntary voluntary) {
        this.voluntary = voluntary;
    }

    public void changeRemainingDays(Float remainingDays) {
        Objects.requireNonNull(remainingDays);
        this.remainingDays = remainingDays;
    }
}
