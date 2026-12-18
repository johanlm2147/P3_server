package com.cassconnect.server.repository;

import com.cassconnect.server.entity.Participants.Participants;
import com.cassconnect.server.entity.Participants.ParticipantId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ParticipantsRepository extends JpaRepository<Participants, ParticipantId> {

    // Finder alle deltagere på en bestemt aktivitet
    List<Participants> findByActivity_ActivityId(Long activityId);

    // Finder alle deltagelser for en bestemt bruger
    List<Participants> findByUser_UserId(Long userId);

    void deleteByUser_UserIdAndActivity_ActivityId(Long userId, Long activityId);

    List<Participants> findByUser_UserIdAndStatus(
            Long userId,
            String status
    );
    // fjerner alle relationer til en aktivitet
    void deleteAllByActivity_ActivityId(Long activityId);

    void deleteByActivity_ActivityId(Long activityId);


}
