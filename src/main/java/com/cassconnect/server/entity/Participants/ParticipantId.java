//https://www.baeldung.com/jpa-composite-primary-keys

package com.cassconnect.server.entity.Participants;

import java.io.Serializable;
import java.util.Objects;

//Sætter userid og activity til en composited primarykey - Bruges i Participants table
public class ParticipantId implements Serializable {

    private Long user;
    private Long activity;

    public ParticipantId() {


    }

    // equals and hashes
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ParticipantId that = (ParticipantId) o;
        return Objects.equals(user, that.user) && Objects.equals(activity, that.activity);
    }

    @Override
    public int hashCode() {
        return Objects.hash(user, activity);
    }

    public Long getUser() {
        return user;
    }

    public void setUser(Long user) {
        this.user = user;
    }

    public Long getActivity() {
        return activity;
    }

    public void setActivity(Long activity) {
        this.activity = activity;
    }


}



