package com.example.coworkingsempresariales.service.impl;

import com.example.coworkingsempresariales.dto.PersonRequestDto;
import com.example.coworkingsempresariales.dto.PersonResponseDto;
import com.example.coworkingsempresariales.entity.Person;
import com.example.coworkingsempresariales.exception.BadRequestException;
import com.example.coworkingsempresariales.repository.PersonRepository;
import com.example.coworkingsempresariales.service.PersonService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class PersonServiceImpl implements PersonService {

    private final PersonRepository personRepository;

    @Override
    public PersonResponseDto createPerson(PersonRequestDto personRequestDto) {
        if(personRepository.existsByPersDocument(personRequestDto.getDocument())) {
            throw new BadRequestException("Document already exists");
        }

        Person person = new Person();
        person.setPersDocument(personRequestDto.getDocument());
        person.setPersName(personRequestDto.getName());
        person.setPersEmail(personRequestDto.getEmail());

        Person created = personRepository.save(person);

        return toResponseDto(created);
    }

    private PersonResponseDto toResponseDto(Person person) {
        return new PersonResponseDto(
                person.getPersonId(),
                person.getPersName(),
                person.getPersDocument(),
                person.getPersEmail()
        );
    }
}
