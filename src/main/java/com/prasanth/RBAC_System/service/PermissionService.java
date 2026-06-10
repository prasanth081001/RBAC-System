package com.prasanth.RBAC_System.service;

import com.prasanth.RBAC_System.DTO.PermissionRequest;
import com.prasanth.RBAC_System.Entity.PermissionEntity;

import java.util.List;

public interface PermissionService {
    PermissionEntity createPermission(
            PermissionRequest request);

    List<PermissionEntity> getAllPermissions();

    PermissionEntity updatePermission(
            Long id,
            PermissionRequest request);

    void deletePermission(Long id);
}
