package com.example.coworkingsempresariales.service.impl;

import com.example.coworkingsempresariales.dto.LoginRequestDto;
import com.example.coworkingsempresariales.dto.LoginResponseDto;
import com.example.coworkingsempresariales.entity.User;
import com.example.coworkingsempresariales.repository.UserRepository;
import com.example.coworkingsempresariales.security.JwtUtil;
import com.example.coworkingsempresariales.service.AuthService;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;

    @Override
    public LoginResponseDto login(LoginRequestDto request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getEmail());

        User user = userRepository.findByUserEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        String token = jwtUtil.generateToken(userDetails, user.getUserRole().name());

        return new LoginResponseDto(token, user.getUserEmail(), user.getUserRole().name());
    }
}
