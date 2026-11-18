package com.cassconnect.server.repository;

import com.cassconnect.server.entity.MemberRelation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MemberRelationRepository extends JpaRepository<MemberRelation, Long> {

    //finds all members of one group
    List<MemberRelation> findByGroupGroupId(Long groupId);

    //finds all groups one user is a member of
    List<MemberRelation> findByUserUserId(Long userId);

}