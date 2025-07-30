package com.vnu.trak_in.administration.readmodel.agency;

import com.vnu.trak_in.agency.model.Agency;

public class AgencyDTO {
    private Integer id;
    private String name;

    public AgencyDTO(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    public static AgencyDTO fromAgency(Agency agency) {
        return new AgencyDTO(
            agency.getId(),
            agency.getName()
        );
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
