package com.prasanth.RBAC_System.service;

import com.prasanth.RBAC_System.Entity.LoginHistory;
import com.prasanth.RBAC_System.Repository.LoginHistoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class LoginHistoryService {
    private final LoginHistoryRepository loginHistoryRepository;

    public void saveLoginHistory(
            String username,
            String status,
            String ipAddress) {

        LoginHistory history = LoginHistory.builder()
                .username(username)
                .status(status)
                .ipAddress(ipAddress)
                .loginTime(LocalDateTime.now())
                .build();

        loginHistoryRepository.save(history);
    }

}
