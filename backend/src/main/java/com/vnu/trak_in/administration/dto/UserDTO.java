package com.vnu.trak_in.administration.dto;

import com.vnu.trak_in.user.entity.User;

import java.util.ArrayList;
import java.util.List;

public record UserDTO(Integer id, String username, String firstName, String lastName, Integer identificationNumber, String role) {

    public static Iterable<UserDTO> fromUsers(Iterable<User> users) {
        List<UserDTO> usersDTO = new ArrayList<>();
        for (User user : users) {
            usersDTO.add(UserDTO.fromUser(user));
        }

        return usersDTO;
    }

    public static UserDTO fromUser(User user) {
        return new UserDTO(user.getId(), user.getUsername(), user.getFirstName(), user.getLastName(), user.getIdentificationNumber(), user.getAuthority());
    }
}
