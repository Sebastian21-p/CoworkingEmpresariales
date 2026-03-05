package com.example.coworkingsempresariales.service;

import com.example.coworkingsempresariales.dto.PersonRequestDto;
import com.example.coworkingsempresariales.dto.PersonResponseDto;

public interface PersonService {

    PersonResponseDto createPerson(PersonRequestDto personRequestDto);

}
