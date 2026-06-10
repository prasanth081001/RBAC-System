package com.prasanth.RBAC_System.service.impl;

import com.prasanth.RBAC_System.DTO.PermissionRequest;
import com.prasanth.RBAC_System.Entity.PermissionEntity;
import com.prasanth.RBAC_System.Repository.PermissionRepository;
import com.prasanth.RBAC_System.service.PermissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PermissionServiceImpl implements PermissionService {
    private final PermissionRepository permissionRepository;

    @Override
    public PermissionEntity createPermission(
            PermissionRequest request) {

        if(permissionRepository.existsByPermissionName(
                request.getPermissionName())) {

            throw new RuntimeException(
                    "Permission already exists");
        }

        PermissionEntity permission =
                PermissionEntity.builder()
                        .permissionName(
                                request.getPermissionName())
                        .description(
                                request.getDescription())
                        .build();

        return permissionRepository.save(permission);
    }

    @Override
    public List<PermissionEntity> getAllPermissions() {
        return permissionRepository.findAll();
    }

    @Override
    public PermissionEntity updatePermission(
            Long id,
            PermissionRequest request) {

        PermissionEntity permission =
                permissionRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Permission not found"));

        permission.setPermissionName(
                request.getPermissionName());

        permission.setDescription(
                request.getDescription());

        return permissionRepository.save(permission);
    }

    @Override
    public void deletePermission(Long id) {

        permissionRepository.deleteById(id);
    }
}
