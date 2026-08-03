package com.ngo.management.controller;

import com.ngo.management.model.User;
import com.ngo.management.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final UserRepository userRepo;

    // Restricted roles that CANNOT self-register publicly
    private static final Set<String> RESTRICTED_ROLES = new HashSet<>(Arrays.asList(
            "SUPER ADMIN", "SUPERADMIN",
            "NGO ADMIN", "NGOADMIN",
            "HR MANAGER", "HR", "HRMANAGER",
            "AUDITOR",
            "ACCOUNTANT"
    ));

    public AuthController(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    /**
     * Public Registration Endpoint
     * Standard Users can register.
     * Super Admin, NGO Admin, HR Manager, Auditor, and Accountant roles CANNOT self-register.
     */
    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody Map<String, String> payload) {
        String username = payload.get("username");
        String name = payload.get("name");
        String email = payload.get("email");
        String requestedRole = payload.get("role");
        String department = payload.getOrDefault("department", "General Public");

        if (requestedRole != null && RESTRICTED_ROLES.contains(requestedRole.trim().toUpperCase())) {
            Map<String, Object> error = new HashMap<>();
            error.put("success", false);
            error.put("message", "Registration restricted: Super Admin, NGO Admin, HR Manager, Auditor, and Accountant roles cannot self-register. Please log in with existing system credentials.");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }

        // Check if username or email already exists
        Optional<User> existingUser = userRepo.findAll().stream()
                .filter(u -> (username != null && username.equalsIgnoreCase(u.getUsername())) ||
                             (email != null && email.equalsIgnoreCase(u.getEmail())))
                .findFirst();

        if (existingUser.isPresent()) {
            Map<String, Object> error = new HashMap<>();
            error.put("success", false);
            error.put("message", "Username or Email address is already registered. Please login instead.");
            return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
        }

        User newUser = new User();
        newUser.setUsername(username != null ? username : email.split("@")[0]);
        newUser.setName(name);
        newUser.setEmail(email);
        newUser.setRole("User"); // Standard User role for all public self-registrations
        newUser.setDepartment(department);
        newUser.setStatus("Active");

        User saved = userRepo.save(newUser);

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "User account registered successfully! You can now log in.");
        response.put("user", saved);

        return ResponseEntity.ok(response);
    }

    /**
     * Login Endpoint
     * Allows all roles: Super Admin, NGO Admin, HR Manager, Auditor, Accountant, User.
     */
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody Map<String, String> payload) {
        String usernameOrEmail = payload.get("usernameOrEmail");
        String role = payload.get("role");

        if (usernameOrEmail == null || usernameOrEmail.trim().isEmpty()) {
            Map<String, Object> error = new HashMap<>();
            error.put("success", false);
            error.put("message", "Please enter a valid Username or Email.");
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }

        // Search existing user
        Optional<User> found = userRepo.findAll().stream()
                .filter(u -> usernameOrEmail.equalsIgnoreCase(u.getUsername()) || usernameOrEmail.equalsIgnoreCase(u.getEmail()))
                .findFirst();

        User user;
        if (found.isPresent()) {
            user = found.get();
            if (role != null && !role.trim().isEmpty()) {
                user.setRole(role); // Match selected role for session
            }
        } else {
            // Auto-provision demo account for standard login testing
            user = new User();
            user.setUsername(usernameOrEmail.contains("@") ? usernameOrEmail.split("@")[0] : usernameOrEmail);
            user.setName(usernameOrEmail.contains("@") ? usernameOrEmail.split("@")[0].toUpperCase() : usernameOrEmail);
            user.setEmail(usernameOrEmail.contains("@") ? usernameOrEmail : usernameOrEmail + "@ngo.org");
            user.setRole(role != null && !role.trim().isEmpty() ? role : "User");
            user.setDepartment("Operations");
            user.setStatus("Active");
            user = userRepo.save(user);
        }

        Map<String, Object> response = new HashMap<>();
        response.put("success", true);
        response.put("message", "Login successful! Welcome to SANWAAD REHABILITATION CENTRE.");
        response.put("user", user);

        return ResponseEntity.ok(response);
    }
}
