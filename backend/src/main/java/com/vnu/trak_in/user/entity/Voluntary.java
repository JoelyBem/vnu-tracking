package com.vnu.trak_in.user.entity;

import com.vnu.trak_in.EventReleasable;
import com.vnu.trak_in.exception.DomainException;
import com.vnu.trak_in.leave.entity.LeaveType;
import com.vnu.trak_in.leave.entity.RemainingLeave;
import com.vnu.trak_in.user.AbstractEvent;
import com.vnu.trak_in.user.entity.event.VoluntaryCreated;
import jakarta.persistence.*;

import java.util.*;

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

    public Optional<RemainingLeave> findRemainingLeave(LeaveType type) {
        return this.remainingLeaves.stream()
                .filter(leave -> leave.getType().equals(type))
                .findFirst();
    }

    public RemainingLeave getRemainingLeave(LeaveType type) {
        return this.findRemainingLeave(type).orElseThrow(() -> new DomainException("Voluntary doesn't have a leave with type " + type + "."));
    }
}
