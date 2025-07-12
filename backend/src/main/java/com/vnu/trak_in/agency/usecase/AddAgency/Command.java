package com.vnu.trak_in.agency.usecase.AddAgency;

public class Command {
    private String name;

    public Command(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}
