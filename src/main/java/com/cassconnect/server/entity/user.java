package com.cassconnect.server.entity;

import org.yaml.snakeyaml.events.Event;

public class user {
    private int ID;
    private String Name;
    private String PhoneNumber;

    public user(int ID, String Name, String PhoneNumber){
        this.ID= ID;
        this.Name=Name;
        this.PhoneNumber=PhoneNumber;
    }

    public String getPhoneNumber() {
        return PhoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        PhoneNumber = phoneNumber;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }
}
