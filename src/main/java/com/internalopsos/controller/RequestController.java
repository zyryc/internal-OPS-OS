package com.internalopsos.controller;

import com.internalopsos.entity.Request;
import com.internalopsos.entity.User;
import com.internalopsos.service.AuditService;
import com.internalopsos.service.RequestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/requests")
public class RequestController {

    @Autowired
    private RequestService requestService;

    @Autowired
    private AuditService auditService;

    @GetMapping
    public String viewRequests(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        // TODO: map userDetails -> User entity
        Long userId = 1L; // placeholder
        List<Request> requests = requestService.getRequestsByUser(userId);
        model.addAttribute("requests", requests);
        return "requests";
    }

    @GetMapping("/submit")
    public String showSubmitForm() {
        return "request-form";
    }

    @PostMapping("/submit")
    public String submitRequest(@AuthenticationPrincipal UserDetails userDetails,
                                @RequestParam String type,
                                @RequestParam String dataJson) {
        // TODO: map userDetails -> User entity
        User user = new User();
        user.setId(1L); // placeholder
        Request request = requestService.submitRequest(user, type, dataJson);
        auditService.log("Request", request.getId(), "SUBMITTED", user.getName(), dataJson);
        return "redirect:/requests";
    }

    @PostMapping("/approve")
    public String approveRequest(@RequestParam Long requestId) {
        Request request = requestService.updateRequestStatus(requestId, "APPROVED");
        auditService.log("Request", request.getId(), "APPROVED", "Manager", "");
        return "redirect:/requests";
    }

    @PostMapping("/reject")
    public String rejectRequest(@RequestParam Long requestId,
                                @RequestParam String comment) {
        Request request = requestService.updateRequestStatus(requestId, "REJECTED");
        auditService.log("Request", request.getId(), "REJECTED", "Manager", comment);
        return "redirect:/requests";
    }
}
