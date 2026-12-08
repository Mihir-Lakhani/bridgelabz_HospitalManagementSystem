/*
 * Looks up the roles stored in the database.
 */

package com.example.HospitalManagementSystem.repository;

import com.example.HospitalManagementSystem.entity.Role;
import com.example.HospitalManagementSystem.enums.RoleType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {

        // Look up a role by its name.
        public Optional<Role> findByName(RoleType name);

}
