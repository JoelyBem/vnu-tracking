package com.vnu.trak_in.leave.usecase.approve;

public class Command {
    private final Integer id;
    private final Integer managerId;

    public Command(Integer id, Integer managerId) {
        this.id = id;
        this.managerId = managerId;
    }

    public Integer getId() {
        return this.id;
    }

    public Integer getManagerId() {
        return managerId;
    }
}
