package com.internalopsos.config;

import com.internalopsos.entity.Request;
import com.internalopsos.entity.Role;
import com.internalopsos.entity.User;
import com.internalopsos.repository.RequestRepository;
import com.internalopsos.repository.RoleRepository;
import com.internalopsos.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.HashSet;
import java.util.Set;

@Configuration
public class SeedData {

    @Bean
    CommandLineRunner initDatabase(RoleRepository roleRepo, 
                                   UserRepository userRepo, 
                                   RequestRepository requestRepo) {
        return args -> {

            // 1️⃣ Seed Roles
            Role userRole = roleRepo.save(new Role(null, "USER"));
            Role managerRole = roleRepo.save(new Role(null, "MANAGER"));
            Role adminRole = roleRepo.save(new Role(null, "ADMIN"));
            Role hrRole = roleRepo.save(new Role(null, "HR"));
            Role financeRole = roleRepo.save(new Role(null, "FINANCE"));

            // 2️⃣ Password encoder
            BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

            // 3️⃣ Seed Users 
            // Constructor order: (id, email, password, name, username, department, roles)
            User alice = new User(null, "alice@example.com", encoder.encode("password"), 
                                 "Alice", "alice_user", "Engineering", new HashSet<>(Set.of(userRole)));
            
            User bob = new User(null, "bob@example.com", encoder.encode("password"), 
                               "Bob", "bob_user", "Engineering", new HashSet<>(Set.of(managerRole)));
            
            User charlie = new User(null, "charlie@example.com", encoder.encode("password"), 
                                   "Charlie", "charlie_admin", "Admin", new HashSet<>(Set.of(adminRole)));
            
            User dana = new User(null, "dana@example.com", encoder.encode("password"), 
                                "Dana", "dana_hr", "HR", new HashSet<>(Set.of(hrRole)));
            
            User ethan = new User(null, "ethan@example.com", encoder.encode("password"), 
                                 "Ethan", "ethan_finance", "Finance", new HashSet<>(Set.of(financeRole)));

            userRepo.saveAll(Set.of(alice, bob, charlie, dana, ethan));

            // 4️⃣ Seed Requests
            Request r1 = new Request(null, alice, "Leave", "{\"days\":3, \"reason\":\"Vacation\"}", "SUBMITTED", null);
            Request r2 = new Request(null, alice, "Purchase", "{\"item\":\"Laptop\", \"cost\":1200}", "SUBMITTED", null);
            Request r3 = new Request(null, alice, "Access", "{\"system\":\"CRM\"}", "SUBMITTED", null);

            requestRepo.saveAll(Set.of(r1, r2, r3));

            System.out.println("✅ Seed data loaded: Roles, Users, Requests");
        };
    }
}