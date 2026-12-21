package com.cassconnect.server.repository;

import com.cassconnect.server.entity.MemberRelation.MemberRelation;
import com.cassconnect.server.entity.MemberRelation.MemberRelationId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MemberRelationRepository extends JpaRepository<MemberRelation, MemberRelationId> {

    //finds all members of one group
    List<MemberRelation> findByGroupGroupId(Long groupId);

    //finds all groups one user is a member of
    List<MemberRelation> findByUserUserId(Long userId);

    //finds one membership by user and group
    Optional<MemberRelation> findByUserUserIdAndGroupGroupId(Long userId, Long groupId);

    void deleteAllByGroup_GroupId(Long GroupId);
}