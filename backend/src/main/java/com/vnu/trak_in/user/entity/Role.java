package com.vnu.trak_in.user.entity;

public enum Role {
    ADMINISTRATOR ("ROLE_ADMINISTRATOR"),
    VOLUNTARY("ROLE_VOLUNTARY"),
    MANAGER("ROLE_MANAGER")
    ;

    public final String name;

    Role(String name) {
        this.name = name;
    }
}
