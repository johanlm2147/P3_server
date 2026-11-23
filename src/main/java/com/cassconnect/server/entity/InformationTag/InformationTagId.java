package com.cassconnect.server.entity.InformationTag;

import java.io.Serializable;
import java.util.Objects;

// Sets information and tag as a composite primary key - used in the InformationTag table
public class InformationTagId implements Serializable {

    private Long information;
    private Long tag;

    public InformationTagId() {
    }

    // equals and hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        InformationTagId that = (InformationTagId) o;
        return Objects.equals(information, that.information) && Objects.equals(tag, that.tag);
    }

    @Override
    public int hashCode() {
        return Objects.hash(information, tag);
    }

    public Long getInformation() {
        return information;
    }

    public void setInformation(Long information) {
        this.information = information;
    }

    public Long getTag() {
        return tag;
    }

    public void setTag(Long tag) {
        this.tag = tag;
    }
}