package com.prasanth.RBAC_System.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RoleRequest {
    @NotBlank
    private String roleName;
    private  String description;
}
