package com.vnu.trak_in.user.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "managers")
public class Manager extends User {
    @Column(nullable = false)
    private String hostAgency;

    public Manager(Integer id, String firstName, String lastName, String username, Sex sex, Integer identificationNumber, String password, String hostAgency) {
        super(id, firstName, lastName, username, sex, identificationNumber, password, Role.MANAGER);
        this.hostAgency = hostAgency;
    }

    public Manager() {
    }

    public String getHostAgency() {
        return this.hostAgency;
    }
}
