package com.ngo.management.controller;

import com.ngo.management.model.User;
import com.ngo.management.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserRepository userRepo;

    public UserController(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    @GetMapping
    public List<User> getAllUsers(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String role) {
        return userRepo.findAll().stream()
                .filter(u -> search == null || search.trim().isEmpty() ||
                        (u.getName() != null && u.getName().toLowerCase().contains(search.toLowerCase())) ||
                        (u.getUsername() != null && u.getUsername().toLowerCase().contains(search.toLowerCase())) ||
                        (u.getEmail() != null && u.getEmail().toLowerCase().contains(search.toLowerCase())))
                .filter(u -> role == null || role.trim().isEmpty() || "All".equalsIgnoreCase(role) || (u.getRole() != null && u.getRole().equalsIgnoreCase(role)))
                .collect(Collectors.toList());
    }

    @PostMapping
    public User createUser(@RequestBody User user) {
        if (user.getStatus() == null) user.setStatus("Active");
        return userRepo.save(user);
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User updated) {
        return userRepo.findById(id).map(u -> {
            u.setUsername(updated.getUsername());
            u.setName(updated.getName());
            u.setEmail(updated.getEmail());
            u.setRole(updated.getRole());
            u.setDepartment(updated.getDepartment());
            u.setStatus(updated.getStatus());
            return ResponseEntity.ok(userRepo.save(u));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        if (userRepo.existsById(id)) {
            userRepo.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
