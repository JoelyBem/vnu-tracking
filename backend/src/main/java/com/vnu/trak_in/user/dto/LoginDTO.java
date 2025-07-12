package com.vnu.trak_in.user.dto;

import jakarta.validation.constraints.NotEmpty;

public class LoginDTO {
    @NotEmpty
    private final String username;

    @NotEmpty
    private final String password;

    public LoginDTO(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return this.username;
    }

    public String getPassword() {
        return this.password;
    }
}
