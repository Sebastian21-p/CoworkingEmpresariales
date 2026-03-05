package com.example.coworkingsempresariales.controller;

import com.example.coworkingsempresariales.dto.UserRequestDto;
import com.example.coworkingsempresariales.dto.UserResponseDto;
import com.example.coworkingsempresariales.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    @PostMapping("/operador")
    public ResponseEntity<UserResponseDto> createOperador(@RequestBody UserRequestDto request) {
        UserResponseDto created = userService.createOperador(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public ResponseEntity<List<UserResponseDto>> findAll() {
        return ResponseEntity.ok(userService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.findById(id));
    }

    @PutMapping("/{userId}/branches/{branchId}")
    public ResponseEntity<UserResponseDto> assignBranch(
            @PathVariable Long userId,
            @PathVariable Long branchId) {
        return ResponseEntity.ok(userService.assignBranch(userId, branchId));
    }
}
