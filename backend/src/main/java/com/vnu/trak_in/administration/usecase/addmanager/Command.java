package com.vnu.trak_in.administration.usecase.addmanager;

import com.vnu.trak_in.user.entity.Sex;

public record Command (String firstName, String lastName, String userName, Sex sex, Integer identificationNumber,
                       String password, Integer hostAgencyId) {
}
