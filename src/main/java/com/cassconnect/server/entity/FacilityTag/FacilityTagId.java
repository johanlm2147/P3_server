package com.cassconnect.server.entity.FacilityTag;
import java.io.Serializable;
import java.util.Objects;

// Sets facility and tag as a composite primary key - used in the FacilityTag table
public class FacilityTagId implements Serializable {

    private Long facility;
    private Long tag;

    public FacilityTagId() {
    }

    // equals and hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        FacilityTagId that = (FacilityTagId) o;
        return Objects.equals(facility, that.facility) && Objects.equals(tag, that.tag);
    }

    @Override
    public int hashCode() {
        return Objects.hash(facility, tag);
    }

    public Long getFacility() {
        return facility;
    }

    public void setFacility(Long facility) {
        this.facility = facility;
    }

    public Long getTag() {
        return tag;
    }

    public void setTag(Long tag) {
        this.tag = tag;
    }
}