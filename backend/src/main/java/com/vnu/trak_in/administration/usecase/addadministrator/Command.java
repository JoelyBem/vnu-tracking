package com.vnu.trak_in.administration.usecase.addadministrator;

public record Command(String firstName, String lastName, String userName, Integer identificationNumber,
                      String password) {
}
