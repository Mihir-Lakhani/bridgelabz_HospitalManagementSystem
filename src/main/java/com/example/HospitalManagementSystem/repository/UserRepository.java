/*
 * Looks up and saves user accounts with JPA.
 */

package com.example.HospitalManagementSystem.repository;

import com.example.HospitalManagementSystem.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Look up the account by username.
    public Optional<User> findByUsername(String username);

    // Look up the account by email.
    public Optional<User> findByEmail(String username);


}
