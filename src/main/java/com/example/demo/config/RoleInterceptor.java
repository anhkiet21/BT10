package com.example.demo.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import com.example.demo.entity.User;
import com.example.demo.entity.UserRole;

@Component
public class RoleInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession session = request.getSession(false);
        User loggedUser = session != null ? (User) session.getAttribute("loggedUser") : null;

        String uri = request.getRequestURI();

        if (loggedUser == null) {
            // Nếu chưa login mà truy cập trang user/admin → redirect login
            if (uri.startsWith("/admin") || uri.startsWith("/user")) {
                response.sendRedirect("/user/login");
                return false;
            }
        } else {
            UserRole role = loggedUser.getRole();

            if (uri.startsWith("/admin") && role != UserRole.ADMIN) {
                // USER cố truy cập admin → redirect về home user
                response.sendRedirect("/user/home");
                return false;
            }

            if (uri.startsWith("/user") && role != UserRole.USER) {
                // ADMIN cố truy cập trang user → redirect về admin home
                response.sendRedirect("/admin/home");
                return false;
            }
        }

        return true; // cho phép request tiếp tục
    }
}
