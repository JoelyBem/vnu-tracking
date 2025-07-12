package com.vnu.trak_in.administration.dto;

import com.vnu.trak_in.user.entity.User;

import java.util.ArrayList;
import java.util.List;

public class UserDTO {
    protected Integer id;
    protected String username;
    protected String firstName;
    protected String lastName;
    protected Integer identificationNumber;

    public UserDTO(Integer id, String username, String firstName, String lastName, Integer identificationNumber) {
        this.identificationNumber = identificationNumber;
        this.username = username;
        this.firstName = firstName;
        this.lastName = lastName;
        this.id = id;
    }

    public static Iterable<UserDTO> fromUsers(Iterable<User> users) {
        List<UserDTO> usersDTO = new ArrayList<>();
        for (User user : users) {
            usersDTO.add(UserDTO.fromUser(user));
        }

        return usersDTO;
    }

    public static UserDTO fromUser(User user) {
        return new UserDTO(user.getId(), user.getUsername(), user.getFirstName(), user.getLastName(), user.getIdentificationNumber());
    }

    public Integer getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public Integer getIdentificationNumber() {
        return identificationNumber;
    }
}
