package com.prasanth.RBAC_System.Controller;

import com.prasanth.RBAC_System.DTO.PermissionRequest;
import com.prasanth.RBAC_System.Entity.PermissionEntity;
import com.prasanth.RBAC_System.service.PermissionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/permissions")
@RequiredArgsConstructor
public class PermissionController {
    private final PermissionService permissionService;

    @PostMapping
    public PermissionEntity createPermission(
            @Valid @RequestBody PermissionRequest request) {

        return permissionService.createPermission(request);
    }

    @GetMapping
    public List<PermissionEntity> getAllPermissions() {

        return permissionService.getAllPermissions();
    }

    @PutMapping("/{id}")
    public PermissionEntity updatePermission(
            @PathVariable Long id,
            @RequestBody PermissionRequest request) {

        return permissionService.updatePermission(id, request);
    }

    @DeleteMapping("/{id}")
    public String deletePermission(
            @PathVariable Long id) {

        permissionService.deletePermission(id);

        return "Permission Deleted Successfully";
    }
}
