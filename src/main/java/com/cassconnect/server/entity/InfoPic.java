package com.cassconnect.server.entity;

import jakarta.persistence.*;

@Entity
public class InfoPic {
    //the primary key is the same value as the information id (one picture per information entry)
    @Id
    @Column(name = "information_id")
    private Long informationId;

    //foreign key to the information table, shares its value with the primary key above
    @OneToOne(optional = false)
    @MapsId
    @JoinColumn(name = "information_id")
    private Information information;

    //the picture itself stored as a BLOB
    @Lob
    @Column(name = "info_pic", columnDefinition = "LONGBLOB")
    private byte[] infoPic;


    //Setters and Getters

    public Long getInformationId() {
        return informationId;
    }

    public void setInformationId(Long informationId) {
        this.informationId = informationId;
    }

    public Information getInformation() {
        return information;
    }

    public void setInformation(Information information) {
        this.information = information;
    }

    public byte[] getInfoPic() {
        return infoPic;
    }

    public void setInfoPic(byte[] infoPic) {
        this.infoPic = infoPic;
    }
}