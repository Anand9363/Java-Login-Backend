package com.example.login_backend.service;

import com.example.login_backend.model.User;
import com.example.login_backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    @Autowired
    private BCryptPasswordEncoder encoder;

    public User findByUsername(String username) {
        return repo.findByUsername(username).orElse(null);
    }

    public User createUser(String username, String password) {
        User u = new User();
        u.setUsername(username);
        u.setPassword(encoder.encode(password));
        u.setFullName(username);
        u.setRole("USER");
        return repo.save(u);
    }
}
