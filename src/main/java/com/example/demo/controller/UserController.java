package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.entity.User;
import com.example.demo.entity.UserRole;
import com.example.demo.service.UserService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    // Hiển thị trang register
    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("user", new User());
        return "register"; // file register.html hoặc register.jsp trong templates
    }

    // Xử lý register với validator
    @PostMapping("/register")
    public String register(@Valid @ModelAttribute("user") User user,
            BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "register"; // có lỗi validate, quay lại form
        }

        String message = userService.register(user);
        model.addAttribute("message", message);
        return "register";
    }

    // Hiển thị trang login
    @GetMapping("/login")
    public String showLoginForm(Model model) {
        model.addAttribute("user", new User());
        return "login";
    }

    // Xử lý login với phân quyền role
    @PostMapping("/login")
    public String login(@Valid @ModelAttribute("user") User user,
            BindingResult result,
            Model model, HttpSession session) {
        if (result.hasErrors()) {
            return "login"; // lỗi validate
        }

        User loggedUser = userService.login(user.getUsername(), user.getPassword());
        if (loggedUser == null) {
            model.addAttribute("error", "Username hoặc password sai!");
            return "login";
        }

        // Lưu user vào session
        session.setAttribute("loggedUser", loggedUser);

        // Phân quyền role
        if (loggedUser.getRole() == UserRole.ADMIN) {
            return "redirect:/admin/home";
        } else {
            return "redirect:/user/home";
        }
    }

    // Logout
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/user/login";
    }

    @GetMapping("/home")
    public String userHome(HttpSession session, Model model) {
        User loggedUser = (User) session.getAttribute("loggedUser");
        if (loggedUser == null) {
            return "redirect:/user/login";
        }
        model.addAttribute("user", loggedUser);
        return "user/user_home";
    }

}
