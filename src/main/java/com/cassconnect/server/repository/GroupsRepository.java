package com.cassconnect.server.repository;

import com.cassconnect.server.entity.Activity;
import com.cassconnect.server.entity.Groups;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GroupsRepository extends JpaRepository<Groups, Long> {

    //finds all groups for one information entry
    List<Groups> findByInformationInformationId(Long informationId);
}