package com.example.coworkingsempresariales.service.impl;

import com.example.coworkingsempresariales.dto.BranchRequestDto;
import com.example.coworkingsempresariales.dto.BranchResponseDto;
import com.example.coworkingsempresariales.entity.Branch;
import com.example.coworkingsempresariales.exception.BadRequestException;
import com.example.coworkingsempresariales.repository.BranchRepository;
import com.example.coworkingsempresariales.service.BranchService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class BranchServiceImpl implements BranchService {

    private final BranchRepository branchRepository;

    @Override
    public BranchResponseDto createBranch(BranchRequestDto requestDto) {

        if (branchRepository.existsByBranchName(requestDto.getName())) {
            throw new BadRequestException("Ya existe una sede con el nombre: " + requestDto.getName());
        }

        Branch branch = new Branch();
        branch.setBranchName(requestDto.getName());
        branch.setBranchAddress(requestDto.getAddress());
        branch.setBranchCostHour(requestDto.getCostHour());
        branch.setBranchMaxCapacity(requestDto.getMaxCapacity());

        Branch saved = branchRepository.save(branch);

        return toResponseDto(saved);
    }

    @Override
    public BranchResponseDto updateBranch(Long id, BranchRequestDto requestDto) {
        Branch branch = branchRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("No existe la sede con el id: " + id));

        branch.setBranchName(requestDto.getName());
        branch.setBranchAddress(requestDto.getAddress());
        branch.setBranchCostHour(requestDto.getCostHour());
        branch.setBranchMaxCapacity(requestDto.getMaxCapacity());

        Branch saved = branchRepository.save(branch);

        return toResponseDto(saved);
    }

    @Override
    public void deleteBranch(Long id) {
        if (branchRepository.findById(id).isEmpty()) {
            throw new BadRequestException("No existe la sede con el id: " + id);
        }
        branchRepository.deleteById(id);
    }

    @Override
    public BranchResponseDto findBranchById(Long id) {
        Branch branch = branchRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Sede no encontrada con id: " + id));
        return toResponseDto(branch);
    }

    @Override
    public List<BranchResponseDto> findAll() {
        return branchRepository.findAll()
                .stream()
                .map(this::toResponseDto)
                .toList();
    }

    private BranchResponseDto toResponseDto(Branch branch) {
        return new BranchResponseDto(
                branch.getBranchId(),
                branch.getBranchName(),
                branch.getBranchAddress(),
                branch.getBranchMaxCapacity(),
                branch.getBranchCostHour()
        );
    }
}
