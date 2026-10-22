//entity is a reprsentation of a table in the database

package com.cassconnect.server.entity;
import jakarta.persistence.*;

//A thing that needs to be saved in the database
@Entity
    public class testUser {
    //marks id atribute as primary key
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)//auto increment the id
        private Long id;
        private String name;
        private String phoneNumber;

        //getters and setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    }