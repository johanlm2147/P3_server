package com.cassconnect.server.entity.InformationTag;
import com.cassconnect.server.entity.Information;
import com.cassconnect.server.entity.TagList;


import jakarta.persistence.*;

// an information entry can only have each tag once - guaranteed by the composite primary key
@Entity
@IdClass(InformationTagId.class)
public class InformationTag {

    // foreign key to the information table (part of the primary key)
    @Id
    @ManyToOne
    @JoinColumn(name = "information_id")
    private Information information;

    // foreign key to the tag list table (part of the primary key)
    @Id
    @ManyToOne
    @JoinColumn(name = "tag_id")
    private TagList tag;

    // Setters and Getters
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