package com.internalopsos.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/")
public class LoginController {

    @GetMapping("/login")
    public String login(Model model) {
        return "login";
    }

    // @PostMapping("/login")
    // public String loginSubmit(@RequestParam String email, 
    //                         @RequestParam String password,
    //                         RedirectAttributes redirectAttributes) {
    //     // Spring Security will actually handle the authentication
    //     // This method is just for the POST endpoint
    //     return "redirect:/dashboard";
    // }
}