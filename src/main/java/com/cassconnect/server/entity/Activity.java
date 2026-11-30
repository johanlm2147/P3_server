package com.cassconnect.server.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;


@Entity
public class Activity {
    //marks id atribute as primary key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)//auto increment the id
    @Column(name = "activity_id")
    private Long activityId;
    private Long facilityId;

    @OneToOne
    @JoinColumn(name = "information_id")
    private Information information;
    private Long groupId;
    private LocalDateTime startDateTime;
    private LocalDateTime endDateTime;
    private String location;
    private String coordinates;

    public Long getActivityId() {
        return activityId;
    }

    public void setActivityId(Long activityId) {
        this.activityId = activityId;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getCoordinates() {
        return coordinates;
    }

    public void setCoordinates(String coordinates) {
        this.coordinates = coordinates;
    }

    public Long getFacilityId() {
        return facilityId;
    }

    public void setFacilityId(Long facilityId) {
        this.facilityId = facilityId;
    }

    public Long getGroupId() {
        return groupId;
    }

    public void setGroupId(Long groupId) {
        this.groupId = groupId;
    }

    public Information getInformation() {
        return information;
    }

    public void setInformation(Information information) {
        this.information = information;
    }

    public LocalDateTime getStartDateTime() {
        return startDateTime;
    }

    public void setStartDateTime(LocalDateTime startDateTime) {
        this.startDateTime = startDateTime;
    }

    public LocalDateTime getEndDateTime() {
        return endDateTime;
    }

    public void setEndDateTime(LocalDateTime endDateTime) {
        this.endDateTime = endDateTime;
    }
}
