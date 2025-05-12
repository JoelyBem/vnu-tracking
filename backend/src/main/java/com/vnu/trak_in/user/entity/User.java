package com.vnu.trak_in.user.entity;

import jakarta.persistence.*;

@Entity(name = "user")
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(unique = true, nullable = false)
    private Integer identificationNumber;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private boolean enabled;

    @Column(nullable = false)
    private String authority;

    @Embedded
    private ContractDetails contractDetails;

    public User() { }

    public User(String firstName, String lastName, String username, Integer identificationNumber, String password, Role role) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.identificationNumber = identificationNumber;
        this.password = password;
        this.authority = role.name;
    }

    public User(String firstName, String lastName, String username, Integer identificationNumber, String password, Role role, ContractDetails contractDetails) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.identificationNumber = identificationNumber;
        this.password = password;
        this.authority = role.name;
        this.contractDetails = contractDetails;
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

    public ContractDetails getContract() {
        return this.contractDetails;
    }
}
