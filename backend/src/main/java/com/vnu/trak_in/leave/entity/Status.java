package com.vnu.trak_in.leave.entity;

public enum Status {
    APPROVED (2),
    PENDING (1);

    private int weight;

    Status(int weight) {
        this.weight = weight;
    }

    public boolean isGreaterThan(Status s) {
        return this.weight > s.weight;
    }
}
