package com.cassconnect.server.entity;
import jakarta.persistence.*;
import java.time.LocalDate;
import com.fasterxml.jackson.annotation.JsonProperty;


@Entity
    public class User {
    //marks id atribute as primary key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)//auto increment the id
    @Column(name = "user_id")
    private Long userId;

    private String name;

    //does
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;

    @Column(unique = true, nullable = false)
    private String email;
    private String phoneNumber;
    private String fieldOfStudy;
    private String semester;
    private LocalDate signupDate;
    private String adminNote;
    private Boolean banished;
    private Boolean adminRights;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getFieldOfStudy() {
        return fieldOfStudy;
    }

    public void setFieldOfStudy(String fieldOfStudy) {
        this.fieldOfStudy = fieldOfStudy;
    }

    public String getSemester() {
        return semester;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }

    public LocalDate getSignupDate() {
        return signupDate;
    }

    public void setSignupDate(LocalDate signupDate) {
        this.signupDate = signupDate;
    }

    public String getAdminNote() {
        return adminNote;
    }

    public void setAdminNote(String adminNote) {
        this.adminNote = adminNote;
    }

    public Boolean getBanished() {
        return banished;
    }

    public void setBanished(Boolean banished) {
        this.banished = banished;
    }

    public Boolean getAdminRights() {
        return adminRights;
    }

    public void setAdminRights(Boolean adminRights) {
        this.adminRights = adminRights;
    }

}
