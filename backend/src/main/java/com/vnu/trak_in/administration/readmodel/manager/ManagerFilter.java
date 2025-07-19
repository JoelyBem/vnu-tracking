package com.vnu.trak_in.administration.readmodel.manager;

public class ManagerFilter {
    private final String firstName;
    private final String lastName;
    private final String userName;
    private final String hostAgency;
    private final IsEnabled isEnabled;

    public ManagerFilter(String firstName, String lastName, String userName, String hostAgency, IsEnabled isEnabled) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.userName = userName;
        this.hostAgency = hostAgency;
        this.isEnabled = isEnabled;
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

    public String getHostAgency() {
        return hostAgency;
    }

    public IsEnabled getIsEnabled() {
        return isEnabled;
    }

    
}
