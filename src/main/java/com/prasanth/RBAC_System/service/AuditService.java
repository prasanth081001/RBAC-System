package com.prasanth.RBAC_System.service;

import com.prasanth.RBAC_System.Entity.AuditLog;
import com.prasanth.RBAC_System.Repository.AuditLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AuditService {
    private final AuditLogRepository auditLogRepository;

    public void logAction(String username,
                          String action,
                          String moduleName) {

        AuditLog log = AuditLog.builder()
                .username(username)
                .action(action)
                .moduleName(moduleName)
                .actionTime(LocalDateTime.now())
                .build();

        auditLogRepository.save(log);
    }

}
