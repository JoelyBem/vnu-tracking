package com.vnu.trak_in.administration.service;

import java.time.LocalDate;
import java.util.Objects;

import org.springframework.stereotype.Service;

import com.vnu.trak_in.agency.model.Agency;
import com.vnu.trak_in.user.entity.Administrator;
import com.vnu.trak_in.user.entity.ContractDetails;
import com.vnu.trak_in.user.entity.Manager;
import com.vnu.trak_in.user.entity.Sex;
import com.vnu.trak_in.user.entity.Voluntary;
import com.vnu.trak_in.user.repository.UserRepository;

@Service
public class UserFactory {
    private final UserRepository userRepository;

    public UserFactory(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Administrator makeAdministrator(String firstName, String lastName, String userName, Sex sex, Integer identificationNumber, String password) {
        return new Administrator(this.userRepository.getNextSequenceValue(), firstName, lastName, userName, sex, identificationNumber, password);
    }

    public Voluntary makeVoluntary(String firstName, String lastName, String userName, Sex sex, Integer identificationNumber, String password, String regionalUnit, LocalDate eodDate, Integer contractDuration, String dutyStation, LocalDate eodAtDutyStation, Agency hostAgency, String placeOfHomeLeave, Manager manager) {
        Objects.requireNonNull(regionalUnit);
        Objects.requireNonNull(eodDate);
        Objects.requireNonNull(dutyStation);
        Objects.requireNonNull(eodAtDutyStation);
        Objects.requireNonNull(hostAgency);
        Objects.requireNonNull(placeOfHomeLeave);
        ContractDetails details = new ContractDetails(regionalUnit, eodDate, contractDuration, dutyStation, eodAtDutyStation, hostAgency, placeOfHomeLeave, manager);
        return new Voluntary(this.userRepository.getNextSequenceValue(), firstName, lastName, userName, sex, identificationNumber, password, details);
    }

    public Manager makeManager(String firstName, String lastName, String userName, Sex sex, Integer identificationNumber, String password, Agency hostAgency) {
        Objects.requireNonNull(hostAgency);
        return new Manager(this.userRepository.getNextSequenceValue(), firstName, lastName, userName, sex, identificationNumber, password, hostAgency);
    }
}
