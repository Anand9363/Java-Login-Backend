package com.example.login_backend.controller;

import com.example.login_backend.model.User;
import com.example.login_backend.payload.JwtResponse;
import com.example.login_backend.payload.LoginRequest;
import com.example.login_backend.security.JwtUtils;
import com.example.login_backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtils jwtUtils;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody LoginRequest req) {
        if (userService.findByUsername(req.getUsername()) != null) {
            return ResponseEntity.badRequest().body("Username already exists");
        }

        userService.createUser(req.getUsername(), req.getPassword());
        return ResponseEntity.ok("Registered Successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            req.getUsername(),
                            req.getPassword()
                    )
            );
        } catch (AuthenticationException e) {
            return ResponseEntity.status(401).body("Invalid username or password");
        }

        String token = jwtUtils.generateToken(req.getUsername());
        return ResponseEntity.ok(new JwtResponse(token, req.getUsername()));
    }
}
