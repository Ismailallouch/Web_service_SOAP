package com.example.demo.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data               // génère getters + setters + toString
@NoArgsConstructor  // génère constructeur vide
@AllArgsConstructor // génère constructeur avec tous les champs
public class Etudiant {

    private Long id;
    private String nom;
    private String email;

}
