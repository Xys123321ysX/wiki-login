// Yuansheng Xin | S1580870
package com.bit235.wikilogin.controller;

import com.bit235.wikilogin.service.LoginService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

// Register the two login routes with Spring MVC.
@Controller
public class LoginController {
    private final LoginService loginService;

    // Spring injects the service responsible for checking credentials.
    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    // Opening /login renders the form.
    @GetMapping("/login")
    public String showLoginForm() {
        return "login";
    }

    // Bind the two HTML form fields. Missing values are treated as empty.
    @PostMapping("/login")
    public String signIn(@RequestParam(name = "username", defaultValue = "") String username,
                         @RequestParam(name = "password", defaultValue = "") String password,
                         Model model) {
        if (loginService.matches(username, password)) {
            // Pass only the username to the welcome view.
            model.addAttribute("username", username);
            return "welcome";
        }

        // Show the same retry message for either incorrect field.
        model.addAttribute("message", "The username or password is incorrect.");
        return "login-error";
    }
}
