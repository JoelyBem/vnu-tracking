package com.vnu.trak_in.service;

import com.vnu.trak_in.administration.service.UserFactory;
import com.vnu.trak_in.user.entity.Role;
import com.vnu.trak_in.user.entity.Sex;
import com.vnu.trak_in.user.entity.User;
import com.vnu.trak_in.user.repository.UserRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserFactoryUnitTests {
    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserFactory userFactory;

    @Test
    @DisplayName("Test can create administrator")
    public void administratorCreated() {
        when(userRepository.getNextSequenceValue()).thenReturn(1);

        User administrator = this.userFactory.makeAdministrator("First name", "Last name", "admin", Sex.MALE, 123456, "pass");
        assertEquals("First name", administrator.getFirstName());
        assertEquals("Last name", administrator.getLastName());
        assertEquals("admin", administrator.getUsername());
        assertEquals(123456, administrator.getIdentificationNumber());
        assertEquals("pass", administrator.getPassword());
        assertEquals(Role.ADMINISTRATOR.name, administrator.getAuthority());
    }
}
