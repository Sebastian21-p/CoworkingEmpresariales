package com.example.coworkingsempresariales.controller;

import com.example.coworkingsempresariales.dto.BranchRequestDto;
import com.example.coworkingsempresariales.dto.BranchResponseDto;
import com.example.coworkingsempresariales.dto.PersonRequestDto;
import com.example.coworkingsempresariales.dto.PersonResponseDto;
import com.example.coworkingsempresariales.service.BranchService;
import com.example.coworkingsempresariales.service.PersonService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@AllArgsConstructor
@RestController
@RequestMapping("/api/persons")
@CrossOrigin("*")
public class PersonController {

    private final PersonService personService;

    @PostMapping
    public ResponseEntity<PersonResponseDto> createPerson(@RequestBody PersonRequestDto personRequestDto) {
        PersonResponseDto created = personService.createPerson(personRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }


}
