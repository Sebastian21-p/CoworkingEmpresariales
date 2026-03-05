package com.example.coworkingsempresariales.service;

import com.example.coworkingsempresariales.dto.UserRequestDto;
import com.example.coworkingsempresariales.dto.UserResponseDto;

import java.util.List;

public interface UserService {

    UserResponseDto createOperador(UserRequestDto request);

    List<UserResponseDto> findAll();

    UserResponseDto findById(Long id);

    UserResponseDto assignBranch(Long userId, Long branchId);
}
