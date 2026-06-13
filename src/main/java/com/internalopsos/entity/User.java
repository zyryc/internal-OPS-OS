package com.internalopsos.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.Set;
import java.util.HashSet; // Added for initialization

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "users")
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String email;
    private String password;
    
    // Fix for RequestController: Add this back so getName() works
    private String name; 
    
    // Add this if your Service or Security logic still refers to 'username'
    private String username; 

    private String department;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "user_roles",
        joinColumns = @JoinColumn(name = "user_id"),
        inverseJoinColumns = @JoinColumn(name = "role_id"))
    private Set<Role> roles = new java.util.HashSet<>();
}