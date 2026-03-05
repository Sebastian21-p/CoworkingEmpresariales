package com.example.coworkingsempresariales.entity;


import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "persons", schema = "comun")
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long personId;

    @Column(name = "pers_name")
    private String persName;

    @Column(name = "pers_document", unique = true)
    private String persDocument;

    @Column(name = "pers_email")
    private String persEmail;

}
