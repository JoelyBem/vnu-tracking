package com.vnu.trak_in.user.entity;

import com.vnu.trak_in.Exception.ManagerNotValidException;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.Objects;

@Embeddable
public class ContractDetails {
    @Column
    private String regionalUnit;

    @Temporal(TemporalType.DATE)
    private LocalDate eodDate;

    @Column
    private String dutyStation;

    @Temporal(TemporalType.DATE)
    private LocalDate eodAtDutyStation;

    @Column
    private String hostAgency;

    @Column
    private String placeOfHomeLeave;

    @ManyToOne
    private User manager;

    public ContractDetails() {
    }

    public ContractDetails(String regionalUnit, LocalDate eodDate, String dutyStation, LocalDate eodAtDutyStation, String hostAgency, String placeOfHomeLeave, User manager) {
        Objects.requireNonNull(regionalUnit);
        Objects.requireNonNull(eodDate);
        Objects.requireNonNull(dutyStation);
        Objects.requireNonNull(eodAtDutyStation);
        Objects.requireNonNull(hostAgency);
        Objects.requireNonNull(placeOfHomeLeave);
        Objects.requireNonNull(manager);

        this.regionalUnit = regionalUnit;
        this.eodDate = eodDate;
        this.dutyStation = dutyStation;
        this.eodAtDutyStation = eodAtDutyStation;
        this.hostAgency = hostAgency;
        this.placeOfHomeLeave = placeOfHomeLeave;
        if (!Objects.equals(manager.getAuthority(), Role.MANAGER.name)) {
            throw new ManagerNotValidException("Manager not valid.");
        }
        if (!Objects.equals(manager.getContract().getHostAgency(), this.hostAgency)) {
            throw new ManagerNotValidException("Manager and user should have the same host agency.");
        }
        this.manager = manager;
    }

    public ContractDetails(String hostAgency) {
        Objects.requireNonNull(hostAgency);
        this.hostAgency = hostAgency;
    }

    public String getHostAgency() {
        return this.hostAgency;
    }
}
