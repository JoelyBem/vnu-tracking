package com.vnu.trak_in.user.dto;

public class TokenDTO {
    private String token;
    private String username;

    public TokenDTO(String accessToken, String username) {
        this.token = accessToken;
        this.username = username;
    }

    public String getToken() {
        return this.token;
    }

    public String getUsername() {
        return this.username;
    }
}
