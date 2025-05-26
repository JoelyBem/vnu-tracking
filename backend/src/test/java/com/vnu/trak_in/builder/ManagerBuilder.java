package com.vnu.trak_in.builder;

import com.vnu.trak_in.user.entity.Manager;
import com.vnu.trak_in.user.entity.Sex;

public class ManagerBuilder extends UserBuilder<ManagerBuilder, Manager> {
    private String hostAgency = "UNICEF";

    static ManagerBuilder instance() {
        return new ManagerBuilder();
    }

    public ManagerBuilder withHostAgency(String hostAgency) {
        this.hostAgency = hostAgency;
        return this;
    }

    @Override
    public Manager build() {
        return new Manager(this.id != null ? this.id : this.faker.number().randomDigitNotZero(),
                this.firstName != null ? this.firstName : this.faker.name().firstName(),
                this.lastName != null ? this.lastName : this.faker.name().lastName(),
                this.username != null ? this.username : this.faker.name().username(),
                this.sex != null ? this.sex : Sex.MALE,
                this.identificationNumber != null ? this.identificationNumber : this.faker.number().randomDigitNotZero(),
                this.password != null ? this.password : this.faker.internet().password(),
                hostAgency != null ? this.hostAgency : this.faker.company().name());
    }

    public static ManagerBuilder getInstance() {
        return new ManagerBuilder();
    }
}
