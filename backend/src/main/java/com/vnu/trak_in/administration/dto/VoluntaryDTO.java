package com.vnu.trak_in.administration.dto;

import com.vnu.trak_in.user.entity.Sex;
import com.vnu.trak_in.user.entity.Voluntary;

public class VoluntaryDTO extends UserDTO {
    private String sex;
    private String hostAgency;
    private String dutyStation;


    public VoluntaryDTO(Integer id, String username, String firstName, String lastName, Integer identificationNumber, String sex, String hostAgency, String dutyStation) {
        super(id, username, firstName, lastName, identificationNumber);
        this.sex = sex;
        this.hostAgency = hostAgency;
        this.dutyStation = dutyStation;
    }

    public static VoluntaryDTO fromVoluntary(Voluntary v) {
        return new VoluntaryDTO(v.getId(), v.getUsername(), v.getFirstName(), v.getLastName(), v.getIdentificationNumber(), v.getSex().name(), v.getContract().getHostAgency().getName(), v.getContract().getDutyStation());
    }

    public String getSex() {
        return sex;
    }

    public String getHostAgency() {
        return hostAgency;
    }

    public String getDutyStation() {
        return dutyStation;
    }
}
