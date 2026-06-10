package com.prasanth.RBAC_System.service;

import com.prasanth.RBAC_System.DTO.AssignRoleRequest;
import com.prasanth.RBAC_System.Entity.RoleEntity;

import java.util.List;

public interface RoleService {
    RoleEntity createRole(RoleEntity role);

    RoleEntity updateRole(Long id, RoleEntity role);
    void assignPermissionToRole(
            Long roleId,
            Long permissionId
    );

    void deleteRole(Long id);

    List<RoleEntity> getAllRoles();

    String assignRoleToUser(AssignRoleRequest request);
}
