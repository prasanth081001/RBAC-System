package com.prasanth.RBAC_System.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PermissionRequest {
    @NotBlank
    private String permissionName;

    private String description;
}
