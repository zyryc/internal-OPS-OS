package com.internalopsos.service;

import com.internalopsos.entity.Request;
import com.internalopsos.entity.User;
import com.internalopsos.repository.RequestRepository;
import com.internalopsos.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RequestService {

    @Autowired
    private RequestRepository requestRepository;

    @Autowired
    private UserRepository userRepository;

    public Request submitRequest(User user, String type, String dataJson) {
        Request request = new Request();
        request.setCreatedBy(user);
        request.setType(type);
        request.setStatus("SUBMITTED");
        request.setDataJson(dataJson);
        return requestRepository.save(request);
    }

    public List<Request> getRequestsByUser(Long userId) {
        return requestRepository.findByCreatedById(userId);
    }

    public List<Request> getAllRequests() {
        return requestRepository.findAll();
    }

    public Request updateRequestStatus(Long requestId, String status) {
        Request request = requestRepository.findById(requestId).orElseThrow();
        request.setStatus(status);
        return requestRepository.save(request);
    }

    public void addRequestType(String typeName) {
        // Implementation depends on if you have a separate RequestType table
        // For now, if it's just a string check, you might log it or save to a list
    }

    // Error Fix: getPendingApprovals
    public List<Request> getPendingApprovals(User user) {
        // Logic depends on your business rules (e.g., status is SUBMITTED)
        return requestRepository.findByStatus("SUBMITTED");
    }
}
