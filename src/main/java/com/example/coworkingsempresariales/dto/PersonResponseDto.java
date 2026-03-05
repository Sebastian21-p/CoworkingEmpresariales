package com.example.coworkingsempresariales.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PersonResponseDto {

    private Long id;
    private String name;
    private String document;
    private String email;

}
