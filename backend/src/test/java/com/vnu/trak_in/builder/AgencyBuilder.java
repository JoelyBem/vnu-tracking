package com.vnu.trak_in.builder;

import com.vnu.trak_in.agency.model.Agency;

public class AgencyBuilder extends AbstractBuilder<Agency> {
    private String name;

    public AgencyBuilder withName(String name) {
        this.name = name;
        return this;
    }

    @Override
    public Agency build() {
        return new Agency(
                this.name != null ? this.name : this.faker.company().name()
        );
    }

    public static AgencyBuilder instance() { return new AgencyBuilder(); }
}
