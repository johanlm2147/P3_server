package com.cassconnect.server.repository;

import com.cassconnect.server.entity.FacilityRating;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FacilityRatingRepository extends JpaRepository<FacilityRating, Long> {

    //finds all ratings for one facility
    List<FacilityRating> findByFacilityFacilityId(Long facilityId);

}