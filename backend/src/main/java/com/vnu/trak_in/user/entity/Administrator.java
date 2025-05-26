package com.vnu.trak_in.user.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "administrators")
public class Administrator extends User {

    public Administrator(Integer id, String firstName, String lastName, String username, Sex sex, Integer identificationNumber, String password) {
        super(id, firstName, lastName, username, sex, identificationNumber, password, Role.ADMINISTRATOR);
    }

    public Administrator() {
    }
}
