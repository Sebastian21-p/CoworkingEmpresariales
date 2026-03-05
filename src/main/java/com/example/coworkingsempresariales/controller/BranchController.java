package com.example.coworkingsempresariales.controller;

import com.example.coworkingsempresariales.dto.BranchRequestDto;
import com.example.coworkingsempresariales.dto.BranchResponseDto;
import com.example.coworkingsempresariales.service.BranchService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/api/branches")
public class BranchController {

    private final BranchService branchService;

    @PostMapping
    public ResponseEntity<BranchResponseDto> createBranch(@RequestBody BranchRequestDto branchRequestDto) {
        BranchResponseDto created = branchService.createBranch(branchRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public ResponseEntity<List<BranchResponseDto>> findAll() {
        return ResponseEntity.ok(branchService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BranchResponseDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(branchService.findBranchById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BranchResponseDto> updateBranch(@PathVariable Long id, @RequestBody BranchRequestDto branchRequestDto) {
        return ResponseEntity.ok(branchService.updateBranch(id, branchRequestDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBranch(@PathVariable Long id) {
        branchService.deleteBranch(id);
        return ResponseEntity.noContent().build();
    }

}
