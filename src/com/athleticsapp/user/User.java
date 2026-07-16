package com.athleticsapp.user;

import java.util.UUID;

public class User {
    private String name;
    private String lastName;
    private String email;
    private boolean verified;
    final private UUID id;


    public User(String name, String lastName, String email) {
        this.name = name;
        this.lastName = lastName;
        this.email = email;
        id = UUID.randomUUID();
    }

    User() {
        id = UUID.randomUUID();
    }

    //No setter because the id will be created on Instance creation.
    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isVerified() {
        return verified;
    }

    public void setVerified(boolean verified) {
        this.verified = verified;
    }
}
