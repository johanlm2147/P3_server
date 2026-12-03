package com.cassconnect.server.repository;

import com.cassconnect.server.entity.Activity;
import com.cassconnect.server.entity.Groups;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ActivityRepository extends JpaRepository<Activity, Long> {

    List<Activity> findByGroupId(Long groupId);
}