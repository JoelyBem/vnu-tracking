package com.vnu.trak_in.builder;

import com.vnu.trak_in.user.entity.Sex;
import com.vnu.trak_in.user.entity.User;

abstract public class UserBuilder<T extends UserBuilder, M extends User> extends AbstractBuilder<M> {
    protected Integer id;
    protected String firstName;
    protected String lastName;
    protected String username;
    protected Integer identificationNumber;
    protected String password;
    protected Sex sex;

    public T withId(Integer id) {
        this.id = id;
        return (T) this;
    }

    public T withFirstName(String firstName) {
        this.firstName = firstName;
        return (T) this;
    }

    public T withLastName(String lastName) {
        this.lastName = lastName;
        return (T) this;
    }

    public T withUsername(String username) {
        this.username = username;
        return (T) this;
    }

    public T withIdentificationNumber(Integer identificationNumber) {
        this.identificationNumber = identificationNumber;
        return (T) this;
    }

    public T withPassword(String password) {
        this.password = password;
        return (T) this;
    }

    public T withSex(Sex sex) {
        this.sex = sex;
        return (T) this;
    }
}
