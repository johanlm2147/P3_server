package com.cassconnect.server.repository;

import com.cassconnect.server.entity.FollowGroup;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FollowGroupRepository extends JpaRepository<FollowGroup, Long> {

    //finds all followers of one group
    List<FollowGroup> findByGroupGroupId(Long groupId);

    //finds all groups one user follows
    List<FollowGroup> findByUserUserId(Long userId);

}