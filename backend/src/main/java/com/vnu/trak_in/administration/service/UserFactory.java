package com.vnu.trak_in.administration.service;

import com.vnu.trak_in.user.entity.ContractDetails;
import com.vnu.trak_in.user.entity.Role;
import com.vnu.trak_in.user.entity.User;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Objects;

@Service
public class UserFactory {
    public static User makeAdministrator(String firstName, String lastName, String userName, Integer identificationNumber, String password) {
        return new User(firstName, lastName, userName, identificationNumber, password, Role.ADMINISTRATOR);
    }

    public static User makeVoluntary(String firstName, String lastName, String userName, Integer identificationNumber, String password, String regionalUnit, LocalDate eodDate, String dutyStation, LocalDate eodAtDutyStation, String hostAgency, String placeOfHomeLeave, User manager) {
        Objects.requireNonNull(regionalUnit);
        Objects.requireNonNull(eodDate);
        Objects.requireNonNull(dutyStation);
        Objects.requireNonNull(eodAtDutyStation);
        Objects.requireNonNull(hostAgency);
        Objects.requireNonNull(placeOfHomeLeave);
        ContractDetails details = new ContractDetails(regionalUnit, eodDate, dutyStation, eodAtDutyStation, hostAgency, placeOfHomeLeave, manager);
        return new User(firstName, lastName, userName, identificationNumber, password, Role.VOLUNTARY, details);
    }

    public static User makeManager(String firstName, String lastName, String userName, Integer identificationNumber, String password, String hostAgency) {
        Objects.requireNonNull(hostAgency);
        ContractDetails contract = new ContractDetails(hostAgency);
        return new User(firstName, lastName, userName, identificationNumber, password, Role.MANAGER, contract);
    }
}
