package com.vnu.trak_in.administration.usecase.addmanager;

public record Command (String firstName, String lastName, String userName, Integer identificationNumber,
                       String password, String hostAgency) {
}
