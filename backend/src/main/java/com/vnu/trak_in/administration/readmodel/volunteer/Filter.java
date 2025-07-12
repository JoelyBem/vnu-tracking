package com.vnu.trak_in.administration.readmodel.volunteer;

public class Filter {
    private final String firstName;
    private final String lastName;
    private final IsEnabled isEnabled;
    private final String dutyStation;

    public Filter(String firstName, String lastName, IsEnabled isEnabled, String dutyStation) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.isEnabled = isEnabled;
        this.dutyStation = dutyStation;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public IsEnabled getIsEnabled() {
        return this.isEnabled;
    }

    public String getDutyStation() {
        return this.dutyStation;
    }
}
