package com.prasanth.RBAC_System.Controller;

import com.prasanth.RBAC_System.Entity.AuditLog;
import com.prasanth.RBAC_System.Repository.AuditLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/audit")
@RequiredArgsConstructor
public class AuditController {
    private final AuditLogRepository auditLogRepository;
    @GetMapping
    public List<AuditLog> getAllLLogs(){
        return auditLogRepository.findAll();
    }
}
