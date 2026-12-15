package com.cassconnect.server.repository;

import com.cassconnect.server.entity.InformationTag.InformationTag;
import com.cassconnect.server.entity.InformationTag.InformationTagId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface InformationTagRepository extends JpaRepository<InformationTag, InformationTagId> {

    //finds all tags for one information entry
    List<InformationTag> findByInformationInformationId(Long informationId);

    //finds one information tag by information and tag
    Optional<InformationTag> findByInformationInformationIdAndTagTagId(Long informationId, Long tagId);

    void deleteByInformationInformationId(Long informationId);
}