package com.example.coworkingsempresariales.service.impl;

import com.example.coworkingsempresariales.dto.UserRequestDto;
import com.example.coworkingsempresariales.dto.UserResponseDto;
import com.example.coworkingsempresariales.entity.Branch;
import com.example.coworkingsempresariales.entity.User;
import com.example.coworkingsempresariales.entity.enums.Role;
import com.example.coworkingsempresariales.exception.BadRequestException;
import com.example.coworkingsempresariales.repository.BranchRepository;
import com.example.coworkingsempresariales.repository.UserRepository;
import com.example.coworkingsempresariales.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final BranchRepository branchRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserResponseDto createOperador(UserRequestDto request) {
        if (userRepository.existsByUserEmail(request.getEmail())) {
            throw new BadRequestException("Ya existe un usuario con el email: " + request.getEmail());
        }

        User user = new User();
        user.setUserEmail(request.getEmail());
        user.setUserPassword(passwordEncoder.encode(request.getPassword()));
        user.setUserName(request.getName());
        user.setUserRole(Role.OPERADOR);

        User saved = userRepository.save(user);

        return toResponseDto(saved);
    }

    @Override
    public List<UserResponseDto> findAll() {
        return userRepository.findAll()
                .stream()
                .map(this::toResponseDto)
                .toList();
    }

    @Override
    public UserResponseDto findById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: " + id));
        return toResponseDto(user);
    }

    @Override
    public UserResponseDto assignBranch(Long userId, Long branchId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new BadRequestException("Usuario no encontrado con id: " + userId));

        if (user.getUserRole() != Role.OPERADOR) {
            throw new BadRequestException("Solo se pueden asignar sedes a operadores");
        }

        Branch branch = branchRepository.findById(branchId)
                .orElseThrow(() -> new BadRequestException("Sede no encontrada con id: " + branchId));

        user.getBranches().add(branch);
        userRepository.save(user);

        return toResponseDto(user);
    }

    private UserResponseDto toResponseDto(User user) {
        return new UserResponseDto(
                user.getUserId(),
                user.getUserEmail(),
                user.getUserName(),
                user.getUserRole().name()
        );
    }
}
