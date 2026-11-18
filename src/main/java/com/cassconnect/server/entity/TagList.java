package com.cassconnect.server.entity;

import jakarta.persistence.*;

@Entity
public class TagList {
    //marks id attribute as primary key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)//auto increment the id
    @Column(name = "tag_id")
    private Long tagId;
    private String title;


    //Setters and Getters

    public Long getTagId() {
        return tagId;
    }

    public void setTagId(Long tagId) {
        this.tagId = tagId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}