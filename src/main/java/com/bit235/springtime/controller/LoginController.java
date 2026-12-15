package com.bit235.springtime.controller;

import com.bit235.springtime.service.SecurityUtil;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    // 哈希值：SHA-256("1") 的结果
    private static final String TEST_HASH = "6b86b273ff34fce19d6b804eff5a3f5747ada4eaa22f1d49c01e52ddb7875b4b";

    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String processLogin(
            @RequestParam("username") String username,
            @RequestParam("password") String password,
            HttpSession session,
            Model model) {

        // 检查用户名是否为 "1"，且密码哈希后是否匹配
        if ("1".equals(username) && TEST_HASH.equals(SecurityUtil.hashPassword(password))) {
            session.setAttribute("loggedInUser", username);
            return "redirect:/admin"; 
        } else {
            model.addAttribute("error", "Incorrect username or password. Please try again!");
            return "login";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}