package com.vnu.trak_in.controllers.manager.request;

import jakarta.validation.constraints.NotNull;

public class Approve {
    @NotNull
    private Integer id;

    public Approve(Integer id) {
        this.id = id;
    }

    public Integer getId() {
        return id;
    }
}
