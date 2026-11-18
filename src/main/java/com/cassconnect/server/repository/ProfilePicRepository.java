package com.cassconnect.server.repository;

import com.cassconnect.server.entity.ProfilePic;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfilePicRepository extends JpaRepository<ProfilePic, Long> {

}