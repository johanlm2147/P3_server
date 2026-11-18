package com.cassconnect.server.entity;

import jakarta.persistence.*;

@Entity
@Table(uniqueConstraints = @UniqueConstraint(columnNames = {"facility_id", "user_id"}))//one rating per user per facility
public class FacilityRating {
    //marks id attribute as primary key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)//auto increment the id
    @Column(name = "facility_rating_id")
    private Long facilityRatingId;

    //foreign key to the facility table
    @ManyToOne(optional = false)
    @JoinColumn(name = "facility_id")
    private Facility facility;

    //foreign key to the user table
    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id")
    private User user;

    private int rating;


    //Setters and Getters

    public Long getFacilityRatingId() {
        return facilityRatingId;
    }

    public void setFacilityRatingId(Long facilityRatingId) {
        this.facilityRatingId = facilityRatingId;
    }

    public Facility getFacility() {
        return facility;
    }

    public void setFacility(Facility facility) {
        this.facility = facility;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }
}