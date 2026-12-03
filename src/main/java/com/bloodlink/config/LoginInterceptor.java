package com.bloodlink.config;

import jakarta.servlet.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class LoginInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest req, HttpServletResponse res, Object handler) throws Exception {
        String path = req.getRequestURI();
        if (path.startsWith("/login") || path.startsWith("/css/") || path.startsWith("/js/")
                || path.equals("/favicon.ico")) {
            return true;
        }
        if (req.getSession().getAttribute("user") == null) {
            res.sendRedirect("/login");
            return false;
        }
        return true;
    }
}
