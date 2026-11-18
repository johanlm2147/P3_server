package com.cassconnect.server.entity;

import jakarta.persistence.*;

@Entity
public class ProfilePic {
    //the primary key is the same value as the user id (one profile picture per user)
    @Id
    @Column(name = "user_id")
    private Long userId;

    //foreign key to the user table, shares its value with the primary key above
    @OneToOne(optional = false)
    @MapsId
    @JoinColumn(name = "user_id")
    private User user;

    //the profile picture itself stored as a BLOB
    @Lob
    @Column(name = "profile_pic", columnDefinition = "LONGBLOB")
    private byte[] profilePic;


    //Setters and Getters

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public byte[] getProfilePic() {
        return profilePic;
    }

    public void setProfilePic(byte[] profilePic) {
        this.profilePic = profilePic;
    }
}