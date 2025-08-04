package com.vnu.trak_in.builder;

import com.vnu.trak_in.agency.model.Agency;
import com.vnu.trak_in.user.entity.Manager;
import com.vnu.trak_in.user.entity.Sex;

public class ManagerBuilder extends UserBuilder<ManagerBuilder, Manager> {

    private Agency hostAgency;

    public ManagerBuilder withHostAgency(Agency hostAgency) {
        this.hostAgency = hostAgency;
        return this;
    }

    @Override
    public Manager build() {
        Agency agency = this.hostAgency != null ? this.hostAgency : AgencyBuilder.instance().build();

        return new Manager(
            this.id != null ? this.id : this.faker.number().randomDigitNotZero(),
            this.firstName != null ? this.firstName : this.faker.name().firstName(),
            this.lastName != null ? this.lastName : this.faker.name().lastName(),
            this.username != null ? this.username : this.faker.name().username(),
            this.sex != null ? this.sex : Sex.MALE,
            this.identificationNumber != null ? this.identificationNumber : this.faker.number().randomDigitNotZero(),
            this.password != null ? this.password : this.faker.internet().password(),
            agency
        );
    }

    public static ManagerBuilder instance() { return new ManagerBuilder(); }
}
