package com.vnu.trak_in.administration.dto;

import com.vnu.trak_in.user.entity.Manager;

public class ManagerDTO extends UserDTO {
    private String sex;
    private String hostAgency;

    public ManagerDTO(Integer id, String username, String firstName, String lastName, Integer identificationNumber, String sex, String hostAgency) {
        super(id, username, firstName, lastName, identificationNumber);
        this.sex = sex;
        this.hostAgency = hostAgency;
    }

    public static ManagerDTO fromManager(Manager manager) {

        String hostAgencyName = (manager.getHostAgency() != null) ? manager.getHostAgency().getName() : null;

        return new ManagerDTO(
            manager.getId(),
            manager.getUsername(),
            manager.getFirstName(),
            manager.getLastName(),
            manager.getIdentificationNumber(),
            manager.getSex().name(),
            hostAgencyName
        );
    }

    public String getSex() {
        return sex;
    }

    public String getHostAgency() {
        return hostAgency;
    }
}
