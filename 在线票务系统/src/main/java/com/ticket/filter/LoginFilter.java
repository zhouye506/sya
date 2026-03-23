package com.ticket.filter;

import com.ticket.entity.User;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.*;
import java.io.IOException;

@WebFilter("/*")
public class LoginFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {}

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        
        String uri = req.getRequestURI();
        String contextPath = req.getContextPath();
        
        // 放行静态资源和登录注册页面
        if (uri.endsWith(".css") || uri.endsWith(".js") || uri.endsWith(".png") || uri.endsWith(".jpg") ||
            uri.equals(contextPath + "/login") || uri.equals(contextPath + "/register") ||
            uri.equals(contextPath + "/") || uri.equals(contextPath)) {
            chain.doFilter(request, response);
            return;
        }

        HttpSession session = req.getSession(false);
        User user = session != null ? (User) session.getAttribute("user") : null;

        if (user == null) {
            resp.sendRedirect(contextPath + "/login");
            return;
        }

        // 管理员权限检查
        if (uri.startsWith(contextPath + "/admin") && !user.isAdmin()) {
            resp.sendRedirect(contextPath + "/activities");
            return;
        }

        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {}
}
