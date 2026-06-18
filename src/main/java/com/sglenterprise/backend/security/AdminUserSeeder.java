package com.sglenterprise.backend.security;

import com.sglenterprise.backend.entity.AdminUser;
import com.sglenterprise.backend.repository.AdminUserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@Order(1) // Run first to ensure users are set up before other data dependencies
@RequiredArgsConstructor
@Slf4j
public class AdminUserSeeder implements CommandLineRunner {

    private final AdminUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (!userRepository.existsByUsername("admin")) {
            AdminUser admin = AdminUser.builder()
                    .username("admin")
                    // Default admin password (hashed)
                    // WARNING: Change this password on production!
                    .passwordHash(passwordEncoder.encode("admin123"))
                    .role("ROLE_ADMIN")
                    .build();
            userRepository.save(admin);
            log.info("Default admin user created successfully (username: 'admin', password: 'admin123').");
        } else {
            log.info("Admin user 'admin' already exists in the database. Skipping creation.");
        }
    }
}
