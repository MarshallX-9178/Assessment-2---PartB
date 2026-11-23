package com.bit235.springtime.controller;

import com.bit235.springtime.model.User;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {


    private final User adminUser = new User("admin", "123456");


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


        if (adminUser.getUsername().equals(username) && adminUser.getPassword().equals(password)) {

            session.setAttribute("loggedInUser", username);
            return "redirect:/home"; 
        } else {

            model.addAttribute("error", "The login failed. Please check your username and password!");
            return "login";
        }
    }


    @GetMapping("/home")
    public String showHomePage(HttpSession session, Model model) {

        String loggedInUser = (String) session.getAttribute("loggedInUser");
        if (loggedInUser == null) {
            return "redirect:/login"; 
        }
        model.addAttribute("username", loggedInUser);
        return "home"; 
    }


    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate(); 
        return "redirect:/login";
    }
}