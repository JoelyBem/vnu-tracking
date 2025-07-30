package com.vnu.trak_in.administration.dto;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateSerializer;
import com.vnu.trak_in.user.entity.Sex;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.springframework.web.bind.MethodArgumentNotValidException;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * TODO: add specialized serializer/deserializer for date in order to have custom message
 */
public class CreateVoluntaryDTO {
    @NotEmpty(message = "First name should not be empty.")
    private final String firstName;

    @NotEmpty(message = "Last name should not be empty.")
    private final String lastName;

    @NotEmpty(message = "Username should not be empty.")
    private final String userName;

    @NotNull
    private final Sex sex;

    @Positive(message = "Identification number should be positive.")
    @NotNull(message = "Identification number should be specified.")
    private final Integer identificationNumber;

    @NotEmpty(message = "Password should not be empty.")
    private final String password;

    @NotEmpty(message = "Regional unit should not be empty.")
    private final String regionalUnit;

    @JsonSerialize(using = LocalDateSerializer.class)
    @JsonDeserialize(using = LocalDateDeserializer.class)
    private final LocalDate eodDate;

    @Positive(message = "Contract duration (express in month) should be positive.")
    @NotNull(message = "Contract duration (express in month) should be specified.")
    private final Integer contractDuration;

    @NotEmpty(message = "Duty station should not be empty.")
    private final String dutyStation;

    @NotEmpty(message = "EOD at duty station should not be empty.")
    private final String eodAtDutyStation;

    @Positive(message = "Host agency id should be positive.")
    @NotNull(message = "Host agency id should be specified.")
    private final Integer hostAgencyId;

    @NotEmpty(message = "Place of home leave should not be empty.")
    private final String placeOfHomeLeave;

    @NotNull(message = "Voluntary should have a manager.")
    private final Integer managerId;

    private final DateTimeFormatter dateFormatter;

    public CreateVoluntaryDTO(String firstName, String lastName, String userName, String sex, Integer identificationNumber,
                              String password, String regionalUnit, LocalDate eodDate, Integer contractDuration, String dutyStation,
                              String eodAtDutyStation, Integer hostAgencyId, String placeOfHomeLeave, Integer managerId) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.userName = userName;
        try {
            this.sex = Sex.valueOf(sex);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Sex should be MALE or FEMALE.");
        }
        this.identificationNumber = identificationNumber;
        this.password = password;
        this.regionalUnit = regionalUnit;
        this.dutyStation = dutyStation;
        this.hostAgencyId = hostAgencyId;
        this.placeOfHomeLeave = placeOfHomeLeave;
        this.eodDate = eodDate;
        this.contractDuration = contractDuration;
        this.eodAtDutyStation = eodAtDutyStation;
        this.managerId = managerId;

        this.dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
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

    public String getRegionalUnit() {
        return regionalUnit;
    }

    public LocalDate getEodDate() {
        return this.eodDate;
    }

    public String getDutyStation() {
        return dutyStation;
    }

    public LocalDate getEodAtDutyStation() {
        return LocalDate.parse(this.eodAtDutyStation, this.dateFormatter);
    }

    public Integer getHostAgencyId() {
        return hostAgencyId;
    }

    public String getPlaceOfHomeLeave() {
        return placeOfHomeLeave;
    }

    public Integer getManagerId() {
        return managerId;
    }

    public Integer getContractDuration() {
        return this.contractDuration;
    }

    public Sex getSex() {
        return sex;
    }
}


