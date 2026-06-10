package com.prasanth.RBAC_System.service;

import com.prasanth.RBAC_System.Entity.RoleEntity;
import com.prasanth.RBAC_System.Entity.User;
import com.prasanth.RBAC_System.Repository.RoleRepository;
import com.prasanth.RBAC_System.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final AuditService auditService;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    public String assignRoleToUser(Long userId, Long roleId) {

        User user = userRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        RoleEntity role = roleRepository.findById(roleId)
                .orElseThrow(() ->
                        new RuntimeException("Role not found"));

        user.getRoles().add(role);

        userRepository.save(user);
        auditService.logAction(user.getUsername(),
                "ROLE_ASSIGNED","USER_MODULE");
        auditService.logAction("ADMIN","USER_LOCKED","USER_MODULE");

        return "Role assigned successfully";
    }
}
