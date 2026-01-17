package com.kshitij.bookverse.controller;

import com.kshitij.bookverse
.model.User;
import com.kshitij.bookverse
.service.LoginService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.crypto.spec.SecretKeySpec;

@Controller
public class LoginController {

    final LoginService loginService;
    private static byte[] key;
    private static SecretKeySpec secretKey;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    @RequestMapping(value = "/login")
    public String showLoginPage(Model model) {
        User user = new User();
        model.addAttribute("user", user);
        return "login";
    }
}
