package com.example.coworkingsempresariales.config;

import com.example.coworkingsempresariales.entity.User;
import com.example.coworkingsempresariales.entity.enums.Role;
import com.example.coworkingsempresariales.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@AllArgsConstructor
@Component
public class DataLoader implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (!userRepository.existsByUserEmail("admin@mail.com")) {
            User admin = new User();
            admin.setUserEmail("admin@mail.com");
            admin.setUserPassword(passwordEncoder.encode("admin"));
            admin.setUserName("Administrador");
            admin.setUserRole(Role.ADMIN);
            userRepository.save(admin);
            System.out.println(">>> Usuario ADMIN precargado: admin@mail.com / admin");
        }
    }
}
