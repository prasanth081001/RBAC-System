package com.prasanth.RBAC_System.Controller;

import com.prasanth.RBAC_System.Entity.User;
import com.prasanth.RBAC_System.Repository.UserRepository;
import com.prasanth.RBAC_System.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserController {
    private final UserRepository userRepository;
    private final UserService userService;

    @GetMapping("/api/user/profile")
    public String profile(){
        return "Welcome user";
    }
    @GetMapping("/api/admin/users")
    public List<User> getAllUsers(){
        return userRepository.findAll();
    }
    @PostMapping("/api/users/{userId}/roles/{roleId}")
    public ResponseEntity<String> assignRoleToUser(
            @PathVariable Long userId,
            @PathVariable Long roleId) {

        return ResponseEntity.ok(
                userService.assignRoleToUser(userId, roleId));
    }
    @PutMapping("/api/admin/users/{id}/lock")
    public String lockUser(@PathVariable Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setAccountLocked(true);
        userRepository.save(user);

        return "User Locked Successfully";
    }
    @PutMapping("/api/admin/users/{id}/unlock")
    public String unlockUser(@PathVariable Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setAccountLocked(false);
        userRepository.save(user);

        return "User Unlocked Successfully";
    }
}
