package com.vnu.trak_in.service;

import com.vnu.trak_in.administration.service.UserFactory;
import com.vnu.trak_in.user.entity.Role;
import com.vnu.trak_in.user.entity.User;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class UserFactoryUnitTests {

    @Test
    @DisplayName("Test can create administrator")
    public void administratorCreated() {
        User administrator = UserFactory.makeAdministrator("First name", "Last name", "admin", 123456, "pass");
        assertEquals("First name", administrator.getFirstName());
        assertEquals("Last name", administrator.getLastName());
        assertEquals("admin", administrator.getUsername());
        assertEquals(123456, administrator.getIdentificationNumber());
        assertEquals("pass", administrator.getPassword());
        assertEquals(Role.ADMINISTRATOR.name, administrator.getAuthority());
    }
}
