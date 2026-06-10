package com.prasanth.RBAC_System.Configure;

import com.prasanth.RBAC_System.Entity.RoleEntity;
import com.prasanth.RBAC_System.Repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {
    private final RoleRepository roleRepository;

    @Bean
    CommandLineRunner initRoles(){
        return args -> {
            if (!roleRepository.existsByRoleName("USER")){
                RoleEntity role=RoleEntity.builder()
                        .roleName("USER")
                        .description("Default User Role")
                        .build();
                roleRepository.save(role);

            }
        };
    }
}
