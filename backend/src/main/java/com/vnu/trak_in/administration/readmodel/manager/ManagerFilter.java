package com.vnu.trak_in.administration.readmodel.manager;

public class ManagerFilter {
    private final String firstName;
    private final String lastName;
    private final String userName;
    private final Integer hostAgencyId;
    private final IsEnabled isEnabled;

    public ManagerFilter(String firstName, String lastName, String userName, Integer hostAgencyId, IsEnabled isEnabled) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.userName = userName;
        this.hostAgencyId = hostAgencyId;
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

    public Integer getHostAgencyId() {
        return hostAgencyId;
    }

    public IsEnabled getIsEnabled() {
        return isEnabled;
    }
 
}
