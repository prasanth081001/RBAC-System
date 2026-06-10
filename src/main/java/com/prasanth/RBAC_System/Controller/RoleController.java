package com.prasanth.RBAC_System.Controller;

import com.prasanth.RBAC_System.DTO.AssignRoleRequest;
import com.prasanth.RBAC_System.Entity.RoleEntity;
import com.prasanth.RBAC_System.service.RoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/roles")
@RequiredArgsConstructor
public class RoleController {
    private final RoleService roleService;

    @PostMapping
    public RoleEntity createRole(
            @RequestBody RoleEntity role) {

        return roleService.createRole(role);
    }

    @PutMapping("/{id}")
    public RoleEntity updateRole(
            @PathVariable Long id,
            @RequestBody RoleEntity role) {

        return roleService.updateRole(id, role);
    }

    @DeleteMapping("/{id}")
    public String deleteRole(
            @PathVariable Long id) {

        roleService.deleteRole(id);

        return "Role Deleted Successfully";
    }

    @GetMapping
    public List<RoleEntity> getAllRoles() {

        return roleService.getAllRoles();
    }

    @PostMapping("/assign")
    public String assignRole(
            @RequestBody AssignRoleRequest request) {

        return roleService.assignRoleToUser(request);
    }
    @PostMapping("/{roleId}/permissions/{permissionId}")
    public String assignPermissionToRole(
            @PathVariable Long roleId,
            @PathVariable Long permissionId) {

        roleService.assignPermissionToRole(
                roleId,
                permissionId);

        return "Permission Assigned Successfully";
    }
}
