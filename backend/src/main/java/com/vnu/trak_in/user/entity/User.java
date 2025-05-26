package com.vnu.trak_in.user.entity;

import jakarta.persistence.*;

@Entity(name = "user")
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public abstract class User {
    @Id
    protected Integer id;

    @Column(nullable = false)
    protected String firstName;

    @Column(nullable = false)
    protected String lastName;

    @Column(unique = true, nullable = false)
    protected String username;

    @Column(unique = true, nullable = false)
    protected Integer identificationNumber;

    @Column(nullable = false)
    protected String password;

    @Column(nullable = false)
    protected boolean enabled;

    @Column(nullable = false)
    protected String authority;

    @Convert(converter = SexConverter.class)
    @Column(nullable = false)
    protected Sex sex;

    public User() { }

    public User(Integer id, String firstName, String lastName, String username, Sex sex, Integer identificationNumber, String password, Role role) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.sex = sex;
        this.identificationNumber = identificationNumber;
        this.password = password;
        this.authority = role.name;
        this.enabled = true;
    }

    public String getAuthority() {
        return this.authority;
    }

    public String getUsername() {
        return this.username;
    }

    public String getPassword() {
        return this.password;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public Integer getIdentificationNumber() {
        return this.identificationNumber;
    }

    public Integer getId() {
        return this.id;
    }

    public Sex getSex() {
        return this.sex;
    }
}
