package com.cassconnect.server.entity;

import jakarta.persistence.*;

@Entity
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "group_id"}))//a user can only be a member of a group once
public class MemberRelation {
    //marks id attribute as primary key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)//auto increment the id
    @Column(name = "member_relation_id")
    private Long memberRelationId;

    //foreign key to the user table
    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id")
    private User user;

    //foreign key to the groups table
    @ManyToOne(optional = false)
    @JoinColumn(name = "group_id")
    private Groups group;

    private String role;


    //Setters and Getters

    public Long getMemberRelationId() {
        return memberRelationId;
    }

    public void setMemberRelationId(Long memberRelationId) {
        this.memberRelationId = memberRelationId;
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

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}