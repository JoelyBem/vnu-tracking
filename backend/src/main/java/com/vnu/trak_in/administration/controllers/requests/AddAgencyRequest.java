package com.vnu.trak_in.administration.controllers.requests;

import jakarta.validation.constraints.NotEmpty;

public class AddAgencyRequest {
    @NotEmpty(message = "Name should not be empty")
    private final String name;

    public AddAgencyRequest(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
