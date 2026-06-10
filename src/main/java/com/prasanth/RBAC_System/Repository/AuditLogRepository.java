package com.prasanth.RBAC_System.Repository;

import com.prasanth.RBAC_System.Entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuditLogRepository extends JpaRepository<AuditLog,Long> {
}
