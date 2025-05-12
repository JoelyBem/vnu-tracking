package com.vnu.trak_in.administration.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Positive;

public class CreateManagerDTO {
    @NotEmpty(message = "First name should not be empty.")
    private final String firstName;

    @NotEmpty(message = "Last name should not be empty.")
    private final String lastName;

    @NotEmpty(message = "Username should not be empty.")
    private final String userName;

    @Positive(message = "Identification number should not be empty and positive.")
    private final Integer identificationNumber;

    @NotEmpty(message = "Password should not be empty.")
    private final String password;

    @NotEmpty(message = "Host agency should not be empty.")
    private final String hostAgency;

    public CreateManagerDTO(String firstName, String lastName, String userName, Integer identificationNumber,
                            String password, String hostAgency) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.userName = userName;
        this.identificationNumber = identificationNumber;
        this.password = password;
        this.hostAgency = hostAgency;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getUserName() {
        return userName;
    }

    public Integer getIdentificationNumber() {
        return identificationNumber;
    }

    public String getPassword() {
        return password;
    }

    public String getHostAgency() {
        return hostAgency;
    }
}
