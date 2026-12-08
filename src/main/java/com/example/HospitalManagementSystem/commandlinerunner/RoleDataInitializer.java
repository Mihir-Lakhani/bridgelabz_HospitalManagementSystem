/*
 * Adds the starting user roles to the database.
 */

package com.example.HospitalManagementSystem.commandlinerunner;

import com.example.HospitalManagementSystem.entity.Role;
import com.example.HospitalManagementSystem.enums.RoleType;
import com.example.HospitalManagementSystem.repository.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.*;

@Component
public class RoleDataInitializer implements CommandLineRunner {

    private RoleRepository roleRepository;

    public RoleDataInitializer(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    // Add the default roles if they are not already saved.
    public void run(String... args){
        for (RoleType roleType : RoleType.values()){
            roleRepository.findByName(roleType)
                    .orElseGet(() ->
                            roleRepository.save(new Role(null, roleType)));
        }
    }
}
