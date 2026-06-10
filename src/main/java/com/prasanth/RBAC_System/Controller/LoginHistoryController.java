package com.prasanth.RBAC_System.Controller;

import com.prasanth.RBAC_System.Entity.LoginHistory;
import com.prasanth.RBAC_System.Repository.LoginHistoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/admin/login-history")
@RequiredArgsConstructor
public class LoginHistoryController {
    private final LoginHistoryRepository repository;

    @GetMapping
    public List<LoginHistory> getAllHistory() {
        return repository.findAll();
    }
}
