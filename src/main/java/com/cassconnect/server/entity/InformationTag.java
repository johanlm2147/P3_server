package com.cassconnect.server.entity;

import jakarta.persistence.*;

@Entity
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"information_id", "tag_id"}))//an information entry can only have each tag once
public class InformationTag {
    //marks id attribute as primary key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)//auto increment the id
    @Column(name = "information_tag_id")
    private Long informationTagId;

    //foreign key to the information table
    @ManyToOne(optional = false)
    @JoinColumn(name = "information_id")
    private Information information;

    //foreign key to the tag list table
    @ManyToOne(optional = false)
    @JoinColumn(name = "tag_id")
    private TagList tag;


    //Setters and Getters

    public Long getInformationTagId() {
        return informationTagId;
    }

    public void setInformationTagId(Long informationTagId) {
        this.informationTagId = informationTagId;
    }

    public Information getInformation() {
        return information;
    }

    public void setInformation(Information information) {
        this.information = information;
    }

    public TagList getTag() {
        return tag;
    }

    public void setTag(TagList tag) {
        this.tag = tag;
    }
}
