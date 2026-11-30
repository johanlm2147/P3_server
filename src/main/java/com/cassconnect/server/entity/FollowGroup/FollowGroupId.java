package com.cassconnect.server.entity.FollowGroup;

import java.io.Serializable;
import java.util.Objects;

// Sets user and group as a composite primary key - used in the FollowGroup table
public class FollowGroupId implements Serializable {

    private Long user;
    private Long group;

    public FollowGroupId() {
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        FollowGroupId that = (FollowGroupId) o;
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