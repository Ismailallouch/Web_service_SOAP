package com.example.demo.repository;

import com.example.demo.model.Etudiant;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Repository  // dit à Spring : "cette classe gère les données"
public class EtudiantRepository {

    //  Simule une base de données en mémoire
    private List<Etudiant> etudiants = new ArrayList<>();

    //  Génère les IDs automatiquement : 1, 2, 3...
    private AtomicLong compteur = new AtomicLong(1);

    //  Ajouter un étudiant
    public Etudiant ajouter(String nom, String email) {
        Etudiant e = new Etudiant(compteur.getAndIncrement(), nom, email);
        etudiants.add(e);
        return e;
    }

    //  Consulter par ID
    public Etudiant findById(Long id) {
        return etudiants.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    //  Lister tous
    public List<Etudiant> findAll() {
        return etudiants;
    }
}