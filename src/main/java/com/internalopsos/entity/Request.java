package com.internalopsos.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "requests")
public class Request {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User createdBy;

    private String type; // Leave, Purchase, Access
    private String status; // SUBMITTED, APPROVED, REJECTED
    private String dataJson; // dynamic form fields
    private LocalDateTime createdAt = LocalDateTime.now();
}
