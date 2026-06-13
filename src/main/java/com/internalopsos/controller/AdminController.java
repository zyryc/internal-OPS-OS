package com.internalopsos.controller;

import com.internalopsos.entity.Role;
import com.internalopsos.entity.User;
import com.internalopsos.entity.Request;
import com.internalopsos.service.UserService;
import com.internalopsos.service.RequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserService userService;

    @Autowired
    private RequestService requestService;

    @GetMapping
    public String adminHome(Model model) {
        List<User> users = userService.getAllUsers();
        List<Request> requests = requestService.getAllRequests();
        List<Role> roles = userService.getAllRoles();

        model.addAttribute("users", users);
        model.addAttribute("requests", requests);
        model.addAttribute("roles", roles);
        return "admin";
    }

    @PostMapping("/user/add")
    public String addUser(@RequestParam String name,
                          @RequestParam String email,
                          @RequestParam String password,
                          @RequestParam String role) {
        userService.createUser(name, email, password, role);
        return "redirect:/admin";
    }

    @PostMapping("/request/type/add")
    public String addRequestType(@RequestParam String typeName) {
        requestService.addRequestType(typeName);
        return "redirect:/admin";
    }
}
