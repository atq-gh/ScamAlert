package GD1.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import GD1.entity.Account;
import GD1.repository.AccountService;
import jakarta.servlet.http.*;

@Controller
public class AuthController {

    @Autowired
    AccountService accountService;

    // LOGIN FORM
    @GetMapping("/login")
    public String loginForm() {
        return "auth/login";
    }

    // XỬ LÝ LOGIN
    @PostMapping("/login")
    public String login(
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam(required = false) String remember,
            HttpSession session,
            HttpServletResponse response,
            Model model
    ) {
        Account acc = accountService.login(username, password);

        if (acc == null) {
            model.addAttribute("message", "Sai tài khoản hoặc mật khẩu");
            return "auth/login";
        }

        // Lưu session
        session.setAttribute("user", acc);

        // Remember me
        if (remember != null) {
            Cookie cookie = new Cookie("remember_user", acc.getUsername());
            cookie.setMaxAge(7 * 24 * 60 * 60); // 7 ngày
            cookie.setPath("/");
            response.addCookie(cookie);
        }

        return "redirect:/";
    }

    // REGISTER FORM
    @GetMapping("/register")
    public String registerForm(Model model) {
        model.addAttribute("account", new Account());
        return "auth/register";
    }

    // XỬ LÝ REGISTER
    @PostMapping("/register")
    public String register(@ModelAttribute Account account, Model model) {

        // ✅ CHECK USERNAME (KHÔNG CHECK ID)
        if (accountService.existsByUsername(account.getUsername())) {
            model.addAttribute("message", "Username đã tồn tại");
            return "auth/register";
        }

        account.setAdmin(false);
        account.setActivated(true);

        accountService.create(account);

        model.addAttribute("message", "Đăng ký thành công, mời đăng nhập");
        return "auth/login";
    }

    // LOGOUT
    @GetMapping("/logout")
    public String logout(HttpSession session, HttpServletResponse response) {
        session.invalidate();

        Cookie cookie = new Cookie("remember_user", null);
        cookie.setMaxAge(0);
        cookie.setPath("/");
        response.addCookie(cookie);

        return "redirect:/login";
    }

    // TỰ ĐĂNG NHẬP BẰNG COOKIE
    @ModelAttribute
    public void autoLogin(HttpServletRequest request, HttpSession session) {

        if (session.getAttribute("user") != null) return;
        if (request.getCookies() == null) return;

        for (Cookie c : request.getCookies()) {
            if ("remember_user".equals(c.getName())) {

                // ✅ TÌM THEO USERNAME
                Account acc = accountService.findByUsername(c.getValue());

                if (acc != null) {
                    session.setAttribute("user", acc);
                }
            }
        }
    }
}
