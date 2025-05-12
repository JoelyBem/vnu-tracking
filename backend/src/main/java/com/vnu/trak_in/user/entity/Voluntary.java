package com.vnu.trak_in.user.entity;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "voluntaries")
public class Voluntary extends User {
    @Embedded
    private ContractDetails contract;

    public ContractDetails getContract() {
        return this.contract;
    }

    public Voluntary() {}

    public Voluntary(Integer id, String firstName, String lastName, String username, Integer identificationNumber, String password, ContractDetails contract) {
        super(id, firstName, lastName, username, identificationNumber, password, Role.VOLUNTARY);
        this.contract = contract;
    }
}
