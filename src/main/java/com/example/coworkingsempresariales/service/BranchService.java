package com.example.coworkingsempresariales.service;

import com.example.coworkingsempresariales.dto.BranchRequestDto;
import com.example.coworkingsempresariales.dto.BranchResponseDto;

import java.util.List;

public interface BranchService {

    BranchResponseDto createBranch(BranchRequestDto branchRequestDto);

    BranchResponseDto updateBranch(Long id, BranchRequestDto branchRequestDto);

    void deleteBranch(Long id);

    BranchResponseDto findBranchById(Long id);

    List<BranchResponseDto> findAll();

}
