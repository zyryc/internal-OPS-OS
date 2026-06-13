package com.internalopsos.service;

import com.internalopsos.entity.User;
import com.internalopsos.entity.Role;
import com.internalopsos.repository.UserRepository;
import com.internalopsos.repository.RoleRepository; // Assuming you have this
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public List<Role> getAllRoles() {
        return roleRepository.findAll();
    }

    public User findByEmail(String email) {
    return userRepository.findByEmail(email).orElse(null); 
    // Or .orElseThrow(() -> new RuntimeException("User not found"));
}

    public void createUser(String username, String email, String password, String roleName) {
    User user = new User();
    user.setUsername(username);
    user.setName(username); // Sets the name field as well
    user.setEmail(email);
    user.setPassword(passwordEncoder.encode(password));
    
    Role role = roleRepository.findByName(roleName);
    if (role != null) {
        // Correct way to assign a role in a @ManyToMany relationship
        user.getRoles().add(role); 
    }
    
    userRepository.save(user);
}
}