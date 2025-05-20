package com.vnu.trak_in.administration.usecase.addvoluntary;

import java.time.LocalDate;

public record Command (String firstName, String lastName, String userName, Integer identificationNumber,
                       String password, String regionalUnit, LocalDate eodDate, Integer contractDuration, String dutyStation,
                       LocalDate eodAtDutyStation, String hostAgency, String placeOfHomeLeave, Integer managerId) {

}
