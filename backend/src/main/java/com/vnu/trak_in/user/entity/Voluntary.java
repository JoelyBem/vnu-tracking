package com.vnu.trak_in.user.entity;

import com.vnu.trak_in.EventReleasable;
import com.vnu.trak_in.exception.DomainException;
import com.vnu.trak_in.leave.entity.LeaveType;
import com.vnu.trak_in.leave.entity.RemainingLeave;
import com.vnu.trak_in.leave.entity.Request;
import com.vnu.trak_in.leave.entity.Status;
import com.vnu.trak_in.user.AbstractEvent;
import com.vnu.trak_in.user.entity.event.VoluntaryCreated;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Stream;

@Entity
@Table(name = "voluntaries")
public class Voluntary extends User implements EventReleasable {
    @Embedded
    private ContractDetails contract;

    public ContractDetails getContract() {
        return this.contract;
    }

    @OneToMany(cascade = {CascadeType.ALL}, fetch = FetchType.EAGER, orphanRemoval = true, targetEntity = RemainingLeave.class)
    @JoinColumn(name = "voluntary_id")
    private Set<RemainingLeave> remainingLeaves = new HashSet<>();

    @OneToMany(cascade = {CascadeType.ALL}, fetch = FetchType.EAGER, orphanRemoval = true, targetEntity = Request.class)
    @JoinColumn(name = "voluntary_id")
    private Set<Request> requestedLeaves = new HashSet<>();

    @Transient
    private List<AbstractEvent> events = new ArrayList<>();

    public Voluntary() {
        this.contract = new ContractDetails();
    }

    public Voluntary(Integer id, String firstName, String lastName, String username, Sex sex, Integer identificationNumber, String password, ContractDetails contract) {
        super(id, firstName, lastName, username, sex, identificationNumber, password, Role.VOLUNTARY);
        this.contract = contract;
        this.events = new ArrayList<>();
        this.events.add(new VoluntaryCreated(this.identificationNumber));
    }

    @Override
    public List<AbstractEvent> releaseEvents() {
        return this.events;
    }

    public void addRemainingLeave(RemainingLeave leave) {
        this.remainingLeaves.add(leave);
        leave.setVoluntary(this);
    }

    public void addLeaveRequest(Request leaveRequest) {
        List<Request> sameRequests = this.getActiveRequestedLeaves(leaveRequest.getRequestedDate().getFromDate());
        if (!sameRequests.isEmpty()) {
            throw new DomainException("Leave request overlap another request.");
        }
        if (leaveRequest.getRequestedDays().toFloat() > this.getRemainingLeave(leaveRequest.getType()).getRemainingDays().toFloat()) {
            throw new DomainException("Not enough leave balance.");
        }
        this.requestedLeaves.add(leaveRequest);
        leaveRequest.setVoluntary(this);
    }

    public Optional<RemainingLeave> findRemainingLeave(LeaveType type) {
        Stream<RemainingLeave> all =  this.remainingLeaves.stream()
                .filter(leave -> leave.getType().equals(type));

        return all.findFirst();
    }

    public RemainingLeave getRemainingLeave(LeaveType type) {
        return this.findRemainingLeave(type).orElseThrow(() -> new DomainException("Voluntary doesn't have a leave with type " + type + "."));
    }

    public List<Request> getRequestedLeaves(LeaveType type) {
        return this.requestedLeaves.stream()
                .filter(leave -> leave.getType().equals(type))
                .toList();
    }

    public List<Request> getActiveRequestedLeaves(LocalDate from) {
        return this.requestedLeaves.stream()
                .filter(leave -> leave.getRequestedDate().getFromDate().isEqual(from) && (leave.getStatus().equals(Status.APPROVED) || leave.getStatus().equals(Status.PENDING)))
                .toList();
    }

    public List<Request> getRequestedLeaves() {
        return this.requestedLeaves.stream().toList();
    }

    public boolean isUnderManagement(Manager manager) {
        return this.contract.getManager().getId().equals(manager.getId());
    }
}
