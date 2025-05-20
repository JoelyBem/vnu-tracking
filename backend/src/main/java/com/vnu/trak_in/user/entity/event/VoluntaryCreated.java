package com.vnu.trak_in.user.entity.event;

import com.vnu.trak_in.user.AbstractEvent;

public class VoluntaryCreated extends AbstractEvent {
    private final Integer identificationNumber;

    public VoluntaryCreated(Integer identificationNumber) {
        this.identificationNumber = identificationNumber;
    }

    public Integer getUserIdentificationNumber() {
        return this.identificationNumber;
    }
}
