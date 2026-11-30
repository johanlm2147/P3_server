package com.cassconnect.server.entity.FacilityTag;

import com.cassconnect.server.entity.Facility;
import com.cassconnect.server.entity.TagList;
import jakarta.persistence.*;

// a facility can only have each tag once - guaranteed by the composite primary key
@Entity
@IdClass(FacilityTagId.class)
public class FacilityTag {

    // foreign key to the facility table (part of the primary key)
    @Id
    @ManyToOne
    @JoinColumn(name = "facility_id")
    private Facility facility;

    // foreign key to the tag list table (part of the primary key)
    @Id
    @ManyToOne
    @JoinColumn(name = "tag_id")
    private TagList tag;

    // Setters and Getters
    public Facility getFacility() {
        return facility;
    }

    public void setFacility(Facility facility) {
        this.facility = facility;
    }

    public TagList getTag() {
        return tag;
    }

    public void setTag(TagList tag) {
        this.tag = tag;
    }
}