package com.cassconnect.server.repository;

import com.cassconnect.server.entity.InformationTag;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InformationTagRepository extends JpaRepository<InformationTag, Long> {

    //finds all tags for one information entry
    List<InformationTag> findByInformationInformationId(Long informationId);

}