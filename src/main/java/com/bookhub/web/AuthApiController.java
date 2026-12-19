package com.bookhub.web;

import com.bookhub.model.User;
import com.bookhub.service.LoginResult;
import com.bookhub.service.LoginService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthApiController {

    public record LoginInput(@NotBlank String username, @NotBlank String password) {}

    private final LoginService loginService;

    public AuthApiController(LoginService loginService) {
        this.loginService = loginService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginInput input, HttpSession session) {
        LoginResult result = loginService.login(input.username().trim(), input.password());
        if (!result.isSuccess()) {
            ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.UNAUTHORIZED, result.getMessage());
            problem.setProperty("code", "INVALID_CREDENTIALS");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(problem);
        }
        session.setAttribute("loginUser", result.getUser());
        return ResponseEntity.ok(Map.of(
                "username", result.getUser().getUsername(),
                "displayName", result.getUser().getDisplayName()
        ));
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(HttpSession session) {
        session.invalidate();
        return ResponseEntity.noContent().build(); // 204 No Content（CH09 P35）
    }

    @GetMapping("/me")
    public ResponseEntity<?> me(HttpSession session) {
        User user = (User) session.getAttribute("loginUser");
        if (user == null) {
            ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.UNAUTHORIZED, "请先登录");
            problem.setProperty("code", "LOGIN_REQUIRED");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(problem);
        }
        return ResponseEntity.ok(Map.of("username", user.getUsername(), "displayName", user.getDisplayName()));
    }
}
