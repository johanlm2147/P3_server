package com.cassconnect.server.repository;

import com.cassconnect.server.entity.Information;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InformationRepository extends JpaRepository<Information, Long> {
    void deleteAllByInformationId(Long informationId);
}