package com.cassconnect.server.entity;

import jakarta.persistence.*;

@Entity
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"facility_id", "tag_id"}))//a facility can only have each tag once
public class FacilityTag {
    //marks id attribute as primary key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)//auto increment the id
    @Column(name = "facility_tag_id")
    private Long facilityTagId;

    //foreign key to the facility table
    @ManyToOne(optional = false)
    @JoinColumn(name = "facility_id")
    private Facility facility;

    //foreign key to the tag list table
    @ManyToOne(optional = false)
    @JoinColumn(name = "tag_id")
    private TagList tag;


    //Setters and Getters

    public Long getFacilityTagId() {
        return facilityTagId;
    }

    public void setFacilityTagId(Long facilityTagId) {
        this.facilityTagId = facilityTagId;
    }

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