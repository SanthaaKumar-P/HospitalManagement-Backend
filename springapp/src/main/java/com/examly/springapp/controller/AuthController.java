package com.examly.springapp.controller;

import com.examly.springapp.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/auth")
public class AuthController {

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> data) {

        // 🔍 DEBUG (keep for now)
        System.out.println("LOGIN DATA: " + data);

        String role = data.get("role");
        String username = data.get("username");
        String password = data.get("password");

        // ❌ Safety check
        if (role == null || username == null || password == null) {
            return ResponseEntity.status(400).body("Missing login fields");
        }

        // ✅ DOCTOR LOGIN
        if (
            role.equals("doctor") &&
            username.equals("doctor") &&
            password.equals("doctor123")
        ) {
            String token = JwtUtil.generateToken(username, role);
            return ResponseEntity.ok(Map.of("token", token));
        }

        // ✅ PATIENT LOGIN
        if (
            role.equals("patient") &&
            username.equals("patient") &&
            password.equals("patient123")
        ) {
            String token = JwtUtil.generateToken(username, role);
            return ResponseEntity.ok(Map.of("token", token));
        }

        // ❌ INVALID
        return ResponseEntity.status(401).body("Invalid Credentials");
    }
}
