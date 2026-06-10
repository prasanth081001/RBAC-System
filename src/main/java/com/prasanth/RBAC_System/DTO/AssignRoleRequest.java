package com.prasanth.RBAC_System.DTO;

import lombok.Data;

@Data
public class AssignRoleRequest {
    private Long userId;
    private String roleName;
}
