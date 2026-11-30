package com.cassconnect.server.entity.Participants;
import com.cassconnect.server.entity.Activity;
import com.cassconnect.server.entity.User;
import jakarta.persistence.*;


@Entity
@IdClass(ParticipantId.class)
public class Participants {

    @Id
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @Id
    @ManyToOne
    @JoinColumn(name = "activity_id")
    private Activity activity;

    private String role;

    private String status;

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Activity getActivity() {
        return activity;
    }

    public void setActivity(Activity activity) {
        this.activity = activity;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}


