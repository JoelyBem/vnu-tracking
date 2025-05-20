package com.vnu.trak_in.leave.usecase.initvoluntaryleave;

public final class Command {
    private final Integer identificationNumber;

    public Command(Integer identificationNumber) {
        this.identificationNumber = identificationNumber;
    }

    public Integer getIdentificationNumber() {
        return this.identificationNumber;
    }
}
