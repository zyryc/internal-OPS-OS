package com.internalopsos.repository;

import com.internalopsos.entity.Request;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;


public interface RequestRepository extends JpaRepository<Request, Long> {
    List<Request> findByStatus(String status); // Add this line
    List<Request> findByCreatedById(Long userId);
}