package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.User;
import com.example.demo.entity.UserRole;
import com.example.demo.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // Đăng ký
    public String register(User user) {
        if (userRepository.findByUsername(user.getUsername()) != null) {
            return "Username đã tồn tại!";
        }
        if (userRepository.findByEmail(user.getEmail()) != null) {
            return "Email đã tồn tại!";
        }

        // Gán role mặc định USER
        user.setRole(UserRole.USER);

        userRepository.save(user);
        return "Đăng ký thành công!";
    }

    // Login
    public User login(String username, String password) {
        User user = userRepository.findByUsername(username);
        if (user == null || !user.getPassword().equals(password)) {
            return null;
        }
        return user;
    }
}
