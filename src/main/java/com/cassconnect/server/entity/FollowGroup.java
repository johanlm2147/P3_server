package com.cassconnect.server.entity;

import jakarta.persistence.*;

@Entity
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "group_id"}))//a user can only follow a group once
public class FollowGroup {
    //marks id attribute as primary key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)//auto increment the id
    @Column(name = "follow_group_id")
    private Long followGroupId;

    //foreign key to the user table
    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id")
    private User user;

    //foreign key to the groups table
    @ManyToOne(optional = false)
    @JoinColumn(name = "group_id")
    private Groups group;


    //Setters and Getters

    public Long getFollowGroupId() {
        return followGroupId;
    }

    public void setFollowGroupId(Long followGroupId) {
        this.followGroupId = followGroupId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Groups getGroup() {
        return group;
    }

    public void setGroup(Groups group) {
        this.group = group;
    }
}