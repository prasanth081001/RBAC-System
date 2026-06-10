package com.prasanth.RBAC_System.Repository;

import com.prasanth.RBAC_System.Entity.LoginHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoginHistoryRepository extends JpaRepository<LoginHistory,Long> {
}
