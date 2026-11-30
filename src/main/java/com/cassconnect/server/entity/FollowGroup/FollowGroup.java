package com.cassconnect.server.entity.FollowGroup;
import com.cassconnect.server.entity.User;
import com.cassconnect.server.entity.Groups;


import jakarta.persistence.*;

// a user can only follow a group once - guaranteed by the composite primary key
@Entity
@IdClass(FollowGroupId.class)
public class FollowGroup {

    // foreign key to the user table (part of the primary key)
    @Id
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    // foreign key to the groups table (part of the primary key)
    @Id
    @ManyToOne
    @JoinColumn(name = "group_id")
    private Groups group;

    // Setters and Getters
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