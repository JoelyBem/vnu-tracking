package com.vnu.trak_in.builder;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

import com.vnu.trak_in.agency.model.Agency;
import com.vnu.trak_in.leave.entity.RemainingLeave;
import com.vnu.trak_in.leave.entity.Request;
import com.vnu.trak_in.user.entity.ContractDetails;
import com.vnu.trak_in.user.entity.Manager;
import com.vnu.trak_in.user.entity.Sex;
import com.vnu.trak_in.user.entity.Voluntary;

public class VoluntaryBuilder extends UserBuilder<VoluntaryBuilder, Voluntary> {
    private String regionalUnit;
    private LocalDate eodDate;
    private Integer contractDuration;
    private String dutyStation;
    private LocalDate eodAtDutyStation;
    private Agency hostAgency;
    private String placeOfHomeLeave;
    private Manager manager;
    private final Set<RemainingLeave> remainingLeaves = new HashSet<>();
    private final Set<Request> leaveRequests = new HashSet<>();


    public VoluntaryBuilder withRegionalUnit(String regionalUnit) {
        this.regionalUnit = regionalUnit;
        return this;
    }

    public VoluntaryBuilder withEodDate(LocalDate eodDate) {
        this.eodDate = eodDate;
        return this;
    }

    public VoluntaryBuilder withDutyStation(String dutyStation) {
        this.dutyStation = dutyStation;
        return this;
    }

    public VoluntaryBuilder withEodAtDutyStation(LocalDate eodAtDutyStation) {
        this.eodAtDutyStation = eodAtDutyStation;
        return this;
    }

    public VoluntaryBuilder withHostAgency(Agency hostAgency) {
        this.hostAgency = hostAgency;
        return this;
    }

    public VoluntaryBuilder withPlaceOfHomeLeave(String placeOfHomeLeave) {
        this.placeOfHomeLeave = placeOfHomeLeave;
        return this;
    }

    public VoluntaryBuilder withManager(Manager manager) {
        this.manager = manager;
        return this;
    }

    public VoluntaryBuilder withContractDuration(Integer contractDuration) {
        this.contractDuration = contractDuration;
        return this;
    }

    public VoluntaryBuilder withRemainingLeave(RemainingLeave r) {
        this.remainingLeaves.add(r);
        return this;
    }

    @Override
    public Voluntary build() {
        Agency hostAgency = this.hostAgency != null ? this.hostAgency : AgencyBuilder.instance().build();
        Voluntary v = new Voluntary(this.id != null ? this.id : this.faker.number().randomDigitNotZero(),
                this.firstName != null ? this.firstName : this.faker.name().firstName(),
                this.lastName != null ? this.lastName : this.faker.name().lastName(),
                this.username != null ? this.username : this.faker.name().username(),
                this.sex != null ? this.sex : Sex.MALE,
                this.identificationNumber != null ? this.identificationNumber : this.faker.number().randomDigitNotZero(),
                this.password != null ? this.password : this.faker.internet().password(),
                new ContractDetails(this.regionalUnit != null ? this.regionalUnit : this.faker.address().cityName(),
                        eodDate != null ? eodDate : LocalDate.now(),
                        contractDuration != null ? contractDuration : this.faker.number().numberBetween(1, 48),
                        dutyStation != null ? dutyStation : this.faker.address().city(),
                        eodAtDutyStation != null ? eodAtDutyStation : LocalDate.now(),
                        hostAgency,
                        placeOfHomeLeave != null ? placeOfHomeLeave : this.faker.address().city(),
                        this.manager != null ? this.manager : ManagerBuilder.instance().withHostAgency(hostAgency).build()));

        if (!this.remainingLeaves.isEmpty()) {
            for (RemainingLeave remainingLeave : this.remainingLeaves) {
                v.addRemainingLeave(remainingLeave);
            }
        }

        if (!this.leaveRequests.isEmpty()) {
            for (Request request : this.leaveRequests) {
                v.addLeaveRequest(request);
            }
        }

        return v;
    }

    public static VoluntaryBuilder instance() {
        return new VoluntaryBuilder();
    }

    public VoluntaryBuilder withLeaveRequest(Request request) {
        this.leaveRequests.add(request);
        return this;
    }
}
