package com.vnu.trak_in.readmodel.leave;

final public class VoluntaryDTO {
    private final Integer id;
    private final Integer identificationNumber;
    private final String firstName;
    private final String lastName;

    public VoluntaryDTO(Integer id, Integer identificationNumber, String firstName, String lastName) {
        this.id = id;
        this.identificationNumber = identificationNumber;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public Integer getId() {
        return id;
    }

    public Integer getIdentificationNumber() {
        return identificationNumber;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }
}
