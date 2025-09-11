package com.vnu.trak_in.user.entity;

import java.util.Objects;

import com.vnu.trak_in.agency.model.Agency;

import com.vnu.trak_in.exception.DomainException;
import com.vnu.trak_in.leave.entity.Request;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "managers")
public class Manager extends User {
    @ManyToOne
    @JoinColumn(name = "agency_id", nullable = false)
    private Agency hostAgency;

    public Manager(Integer id, String firstName, String lastName, String username, Sex sex, Integer identificationNumber, String password, Agency hostAgency) {
        super(id, firstName, lastName, username, sex, identificationNumber, password, Role.MANAGER);
        this.hostAgency = Objects.requireNonNull(hostAgency);
    }


    public Manager() {
    }

    public Agency getHostAgency() {
        return hostAgency;
    }
}
