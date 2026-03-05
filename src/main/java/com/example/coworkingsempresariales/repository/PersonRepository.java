package com.example.coworkingsempresariales.repository;

import com.example.coworkingsempresariales.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PersonRepository extends JpaRepository<Person, Long> {

    Boolean existsByPersDocument(String document);

    Optional<Person> findByPersDocument(String document);

}
