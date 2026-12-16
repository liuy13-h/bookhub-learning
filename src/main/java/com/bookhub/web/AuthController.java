package com.bookhub.web;

import com.bookhub.service.BookService;
import com.bookhub.service.LoginResult;
import com.bookhub.service.LoginService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    private final LoginService loginService;
    private final BookService bookService;

    // Spring IoC 自动注入（不再自己 new！）
    public AuthController(LoginService loginService, BookService bookService) {
        this.loginService = loginService;
        this.bookService = bookService;
    }

    @GetMapping({"/", "/login"})
    public String loginPage() {
        return "login"; // 逻辑视图名 → 自动解析为 templates/login.html
    }

    @PostMapping("/login")
    public String doLogin(@RequestParam(defaultValue = "") String username,
                          @RequestParam(defaultValue = "") String password,
                          HttpSession session,
                          Model model) {
        String cleanUser = username.trim();
        if (cleanUser.isEmpty() || password.isEmpty()) {
            model.addAttribute("error", "借阅证号和密码不能为空");
            return "login"; // 相当于 forward 到 login.html
        }

        LoginResult result = loginService.login(cleanUser, password);
        if (!result.isSuccess()) {
            model.addAttribute("error", result.getMessage());
            model.addAttribute("username", cleanUser);
            return "login";
        }

        session.setAttribute("loginUser", result.getUser());
        return "redirect:/home"; // 相当于 response.sendRedirect("/home")
    }

    @GetMapping("/home")
    public String home(HttpSession session, Model model) {
        if (session.getAttribute("loginUser") == null) {
            return "redirect:/login";
        }
        model.addAttribute("books", bookService.listAllBooks());
        return "home"; // 自动解析为 templates/home.html
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}