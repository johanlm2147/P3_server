package com.cassconnect.server.entity.MemberRelation;

import java.io.Serializable;
import java.util.Objects;

// Sets user and group as a composite primary key - used in the MemberRelation table
public class MemberRelationId implements Serializable {

    private Long user;
    private Long group;

    public MemberRelationId() {
    }

    // equals and hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MemberRelationId that = (MemberRelationId) o;
        return Objects.equals(user, that.user) && Objects.equals(group, that.group);
    }

    @Override
    public int hashCode() {
        return Objects.hash(user, group);
    }

    public Long getUser() {
        return user;
    }

    public void setUser(Long user) {
        this.user = user;
    }

    public Long getGroup() {
        return group;
    }

    public void setGroup(Long group) {
        this.group = group;
    }
}