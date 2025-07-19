package com.vnu.trak_in.administration.dto;

import com.vnu.trak_in.user.entity.Manager;

public class ManagerDTO extends UserDTO {
    private String sex;
    private String hostAgency;


    public ManagerDTO(Integer id, String username, String firstName, String lastName, Integer identificationNumber,String sex, String hostAgency) {
        super(id, username, firstName, lastName, identificationNumber);
        this.sex = sex;
        this.hostAgency = hostAgency;
    }

    public static ManagerDTO fromManager(Manager manager) {
        return new ManagerDTO(manager.getId(),manager.getUsername(),manager.getFirstName(),manager.getLastName(),manager.getIdentificationNumber(),manager.getSex().name(), manager.getHostAgency());
    }

    public String getSex() {
        return sex;
    }

    public String getHostAgency() {
        return hostAgency;
    }

}
