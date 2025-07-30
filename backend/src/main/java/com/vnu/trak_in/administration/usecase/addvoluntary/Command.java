package com.vnu.trak_in.administration.usecase.addvoluntary;

import com.vnu.trak_in.user.entity.Sex;

import java.time.LocalDate;

public record Command (String firstName, String lastName, String userName, Sex sex, Integer identificationNumber,
                       String password, String regionalUnit, LocalDate eodDate, Integer contractDuration, String dutyStation,
                       LocalDate eodAtDutyStation, Integer hostAgencyId, String placeOfHomeLeave, Integer managerId) {

}
