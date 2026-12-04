package com.cassconnect.server.repository;

import com.cassconnect.server.entity.Activity;
import com.cassconnect.server.entity.Groups;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface GroupsRepository extends JpaRepository<Groups, Long> {

    //finds all groups for one information entry
    List<Groups> findByInformationInformationId(Long informationId);

    //finds all groups a user is a member of
    @Query(value = "SELECT g.* FROM P3.groups g " +
            "JOIN member_relation m ON m.group_id = g.group_id " +
            "WHERE m.user_id = :userId",
            nativeQuery = true)
    List<Groups> findGroupsByUserId(@Param("userId") Long userId);
}