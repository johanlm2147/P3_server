//rep er kommunikationen med databasen JpaRepository giver adgang
// til næsten alle funktions til at hente info
//https://docs.spring.io/spring-data/jpa/docs/current/api/org/springframework/data/jpa/repository/JpaRepository.html
package com.cassconnect.server.repository;

import com.cassconnect.server.entity.testUser;
import org.springframework.data.jpa.repository.JpaRepository;

public interface testUserRepository extends JpaRepository<testUser, Long> {}