package com.cassconnect.server.repository;

import com.cassconnect.server.entity.FacilityTag;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FacilityTagRepository extends JpaRepository<FacilityTag, Long> {

    //finds all tags for one facility
    List<FacilityTag> findByFacilityFacilityId(Long facilityId);

}