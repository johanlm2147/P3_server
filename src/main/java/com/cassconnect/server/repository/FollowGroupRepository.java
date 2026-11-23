package com.cassconnect.server.repository;

import com.cassconnect.server.entity.FollowGroup.FollowGroup;
import com.cassconnect.server.entity.FollowGroup.FollowGroupId;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FollowGroupRepository extends JpaRepository<FollowGroup, FollowGroupId> {

    //finds all followers of one group
    List<FollowGroup> findByGroupGroupId(Long groupId);

    //finds all groups one user follows
    List<FollowGroup> findByUserUserId(Long userId);

    //finds one follow relation by user and group
    Optional<FollowGroup> findByUserUserIdAndGroupGroupId(Long userId, Long groupId);

}