package com.prasanth.RBAC_System.service.impl;

import com.prasanth.RBAC_System.DTO.AssignRoleRequest;
import com.prasanth.RBAC_System.Entity.PermissionEntity;
import com.prasanth.RBAC_System.Entity.RoleEntity;
import com.prasanth.RBAC_System.Entity.User;
import com.prasanth.RBAC_System.Repository.PermissionRepository;
import com.prasanth.RBAC_System.Repository.RoleRepository;
import com.prasanth.RBAC_System.Repository.UserRepository;
import com.prasanth.RBAC_System.service.AuditService;
import com.prasanth.RBAC_System.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService {
    private final AuditService auditService;
    private final PermissionRepository permissionRepository;
    private final RoleRepository roleRepository;
    private final UserRepository userRepository;

    @Override
    public RoleEntity createRole(RoleEntity role) {

        return roleRepository.save(role);
    }

    @Override
    public RoleEntity updateRole(Long id, RoleEntity role) {

        RoleEntity existingRole =
                roleRepository.findById(id)
                        .orElseThrow();

        existingRole.setRoleName(role.getRoleName());
        existingRole.setDescription(role.getDescription());

        return roleRepository.save(existingRole);
    }

    @Override
    public void deleteRole(Long id) {

        roleRepository.deleteById(id);
    }

    @Override
    public List<RoleEntity> getAllRoles() {

        return roleRepository.findAll();
    }

    @Override
    public String assignRoleToUser(
            AssignRoleRequest request) {

        User user =
                userRepository.findById(
                                request.getUserId())
                        .orElseThrow();

        RoleEntity role =
                roleRepository.findByRoleName(
                                request.getRoleName())
                        .orElseThrow();

        user.getRoles().add(role);

        userRepository.save(user);

        return "Role Assigned Successfully";
    }
    @Override
    public void assignPermissionToRole(
            Long roleId,
            Long permissionId) {

        RoleEntity role = roleRepository.findById(roleId)
                .orElseThrow(() ->
                        new RuntimeException("Role not found"));

        PermissionEntity permission =
                permissionRepository.findById(permissionId)
                        .orElseThrow(() ->
                                new RuntimeException("Permission not found"));

        role.getPermissions().add(permission);

        roleRepository.save(role);

        auditService.logAction("ADMIN",
                "Permission_ASSIGNED",
                "ROLE_MODULE");

    }
}
