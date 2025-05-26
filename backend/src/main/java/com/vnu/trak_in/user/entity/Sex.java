package com.vnu.trak_in.user.entity;

public enum Sex {
    MALE("M"),
    FEMALE("F");

    private final String code;

    Sex(String code) {
        this.code = code;
    }

    public boolean equals(Sex s) {
        return this.code.equals(s.code);
    }

    public String getCode() {
        return code;
    }
}
