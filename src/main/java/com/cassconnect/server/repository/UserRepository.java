//rep er kommunikationen med databasen JpaRepository giver adgang
// til næsten alle funktions til at hente info
//https://docs.spring.io/spring-data/jpa/docs/current/api/org/springframework/data/jpa/repository/JpaRepository.html
package com.cassconnect.server.repository;


import com.cassconnect.server.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;


public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
}