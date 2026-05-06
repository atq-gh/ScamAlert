package GD1.interceptor;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import GD1.entity.Account;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {

        HttpSession session = request.getSession();
        Account user = (Account) session.getAttribute("user");

        // ❌ Chưa login
        if (user == null) {
            response.sendRedirect("/login");
            return false;
        }

        // ❌ USER vào ADMIN
        if (request.getRequestURI().startsWith("/admin") && !user.getAdmin()) {
            response.sendRedirect("/login");
            return false;
        }

        return true;
    }
}
