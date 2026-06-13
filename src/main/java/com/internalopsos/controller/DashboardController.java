package com.internalopsos.controller;

import com.internalopsos.entity.Request;
import com.internalopsos.entity.User;
import com.internalopsos.service.RequestService;
import com.internalopsos.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class DashboardController {

    @Autowired
    private RequestService requestService;

    @Autowired
    private UserService userService;

    @GetMapping("/dashboard")
    public String dashboard(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        // TODO: map userDetails -> User entity
        User user = userService.findByEmail(userDetails.getUsername());

        // Requests created by the user
        List<Request> myRequests = requestService.getRequestsByUser(user.getId());

        // Requests pending approval (if manager/HR)
        List<Request> pendingApprovals = requestService.getPendingApprovals(user);

        model.addAttribute("myRequests", myRequests);
        model.addAttribute("pendingApprovals", pendingApprovals);
        model.addAttribute("user", user);
        return "dashboard";
    }
}
