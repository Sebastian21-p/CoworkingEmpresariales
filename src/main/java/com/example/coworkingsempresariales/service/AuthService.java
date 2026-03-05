package com.example.coworkingsempresariales.service;

import com.example.coworkingsempresariales.dto.LoginRequestDto;
import com.example.coworkingsempresariales.dto.LoginResponseDto;

public interface AuthService {
    LoginResponseDto login(LoginRequestDto request);
}
