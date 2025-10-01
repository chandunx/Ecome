package com.ecommers.demo.ecommers.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ecommers.demo.ecommers.entity.User;
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByEmail(String email); // Optional: check if user exists
    
    @Query("SELECT u FROM User u WHERE u.username = :username AND u.password = :password")
    Optional<User> findByUsername(String username,String password);
   @Query("SELECT u FROM User u WHERE u.username = :username")
   User findByUserIdSingDetails(@Param("username") String username);

}
