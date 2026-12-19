package com.bookhub.web;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.servlet.HandlerInterceptor;

public class LoginInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
            throws Exception {
        // 浏览器跨域预检 OPTIONS 不带 Cookie，必须直接放行（CH09 P56–P58）
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("loginUser") == null) {
            if (request.getRequestURI().startsWith("/api/")) {
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                response.setContentType("application/problem+json;charset=UTF-8");
                response.getWriter().write(
                        "{\"status\":401,\"title\":\"Unauthorized\",\"detail\":\"请先登录后再访问 API\",\"code\":\"LOGIN_REQUIRED\"}");
                return false;
            }
            response.sendRedirect("/login");
            return false;
        }
        return true;
    }
}