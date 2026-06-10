package com.prasanth.RBAC_System.Repository;

import com.prasanth.RBAC_System.Entity.PermissionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PermissionRepository extends JpaRepository<PermissionEntity,Long> {
    Optional<PermissionEntity> findByPermissionName(String permissionName);

    boolean existsByPermissionName(String permissionName);
}
