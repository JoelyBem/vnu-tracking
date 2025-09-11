package com.vnu.trak_in.user.entity;

import java.time.LocalDate;
import java.util.Objects;

import com.vnu.trak_in.agency.model.Agency;
import com.vnu.trak_in.exception.DomainException;
import com.vnu.trak_in.exception.ManagerNotValidException;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Embeddable
public class ContractDetails {
    @Column(nullable = false)
    private String regionalUnit;

    @Temporal(TemporalType.DATE)
    @Column(nullable = false)
    private LocalDate eodDate;

    @Column(nullable = false)
    private Integer contractDuration;

    @Column(nullable = false)
    private String dutyStation;

    @Temporal(TemporalType.DATE)
    @Column(nullable = false)
    private LocalDate eodAtDutyStation;

    @Column(nullable = false)
    private String placeOfHomeLeave;

    @ManyToOne
    @JoinColumn(name = "manager_id", nullable = false)
    private Manager manager;

    @ManyToOne
    @JoinColumn(name = "agency_id", nullable = false)
    private Agency hostAgency;

    public ContractDetails() {
    }

    public ContractDetails(String regionalUnit, LocalDate eodDate, Integer contractDuration, String dutyStation, LocalDate eodAtDutyStation, Agency hostAgency, String placeOfHomeLeave, Manager manager) {
        Objects.requireNonNull(regionalUnit);
        Objects.requireNonNull(eodDate);
        Objects.requireNonNull(dutyStation);
        Objects.requireNonNull(eodAtDutyStation);
        Objects.requireNonNull(contractDuration);
        Objects.requireNonNull(hostAgency);
        Objects.requireNonNull(placeOfHomeLeave);
        Objects.requireNonNull(manager);

        if (eodDate.isAfter(LocalDate.now())) {
            throw new DomainException("EOD Date should be before today.");
        }
        if (contractDuration <= 0) {
            throw new DomainException("Contract duration should be greater than 0.");
        }

        this.regionalUnit = regionalUnit;
        this.eodDate = eodDate;
        this.contractDuration = contractDuration;
        this.dutyStation = dutyStation;
        this.eodAtDutyStation = eodAtDutyStation;
        this.hostAgency = hostAgency;
        this.placeOfHomeLeave = placeOfHomeLeave;
        if (!Objects.equals(manager.getHostAgency(), this.hostAgency)) {
            throw new ManagerNotValidException("Manager and user should have the same host agency.");
        }
        this.manager = manager;
    }

    public Agency getHostAgency() {
        return this.hostAgency;
    }

    public LocalDate getEodDate() {
        return this.eodDate;
    }

    public Integer getContractDuration() {
        return this.contractDuration;
    }

    public String getDutyStation() {
        return this.dutyStation;
    }

    public Manager getManager() {
        return this.manager;
    }
}
