package com.vnu.trak_in.administration.dto;

import com.vnu.trak_in.user.entity.Sex;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public final class CreateManagerDTO {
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

    @Positive(message = "Host agency id should be positive.")
    @NotNull(message = "Host agency id should be specified.")
    private final Integer hostAgencyId;


    @NotNull
    private final Sex sex;

    public CreateManagerDTO(String firstName, String lastName, String userName, Sex sex, Integer identificationNumber,
                            String password, Integer hostAgencyId) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.userName = userName;
        this.sex = sex;
        this.identificationNumber = identificationNumber;
        this.password = password;
        this.hostAgencyId = hostAgencyId;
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

    public Sex getSex() {
        return sex;
    }

    public Integer getHostAgencyId() {
        return hostAgencyId;
    }
}
