package com.cassconnect.server.repository;

import com.cassconnect.server.entity.Activity;
import com.cassconnect.server.entity.Groups;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import java.util.List;
import java.time.LocalDateTime;

public interface ActivityRepository extends JpaRepository<Activity, Long>, JpaSpecificationExecutor<Activity>  {

    List<Activity> findByGroupId(Long groupId);
    List<Activity> findByEndDateBefore(LocalDateTime time);
    boolean existsByGroupId(Long groupId);
}