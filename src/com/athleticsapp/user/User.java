package com.athleticsapp.user;

import java.time.LocalDateTime;
import java.util.UUID;

public class User {
    String email;
    String name;
    String surname;
    //LocalDateTime createdAt; //This is not the right type, fix it.
    //LocalDateTime updatedAt; //This is not the right type, fix it.
    //boolean deleted = false;
    String athleteNumber;
    UUID id;

    //TODO Implement an enum for user types.


    User(String name, String surname, String email, String athleteNumber) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.athleteNumber = athleteNumber;
        id = UUID.randomUUID();
    }




}
