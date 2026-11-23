package com.cassconnect.server.repository;

import com.cassconnect.server.entity.FacilityTag.FacilityTag;
import com.cassconnect.server.entity.FacilityTag.FacilityTagId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FacilityTagRepository extends JpaRepository<FacilityTag, FacilityTagId> {

    //finds all tags for one facility
    List<FacilityTag> findByFacilityFacilityId(Long facilityId);

    //finds one facility tag by facility and tag
    Optional<FacilityTag> findByFacilityFacilityIdAndTagTagId(Long facilityId, Long tagId);

}