package com.example.demo.endpoint;

import com.example.demo.repository.EtudiantRepository;
import com.example.demo.model.Etudiant;
import com.example.etudiant.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint  // dit à Spring : "cette classe traite les requêtes SOAP"
public class EtudiantEndpoint {

    // Le namespace doit correspondre exactement à celui du XSD
    private static final String NAMESPACE = "http://example.com/etudiant";

    @Autowired
    private EtudiantRepository repository;

    //  Méthode utilitaire : convertit Etudiant → EtudiantType (XML)
    private EtudiantType toEtudiantType(Etudiant e) {
        EtudiantType type = new EtudiantType();
        type.setId(e.getId());
        type.setNom(e.getNom());
        type.setEmail(e.getEmail());
        return type;
    }

    // ========== AJOUTER ==========
    @PayloadRoot(namespace = NAMESPACE, localPart = "ajouterEtudiantRequest")
    @ResponsePayload
    public AjouterEtudiantResponse ajouter(
            @RequestPayload AjouterEtudiantRequest request) {

        Etudiant e = repository.ajouter(
            request.getNom(), 
            request.getEmail()
        );

        AjouterEtudiantResponse response = new AjouterEtudiantResponse();
        response.setEtudiant(toEtudiantType(e));
        return response;
    }

    // ========== CONSULTER PAR ID ==========
    @PayloadRoot(namespace = NAMESPACE, localPart = "getEtudiantRequest")
    @ResponsePayload
    public GetEtudiantResponse getById(
            @RequestPayload GetEtudiantRequest request) {

        Etudiant e = repository.findById(request.getId());

        GetEtudiantResponse response = new GetEtudiantResponse();
        if (e != null) {
            response.setEtudiant(toEtudiantType(e));
        }
        return response;
    }

    // ========== LISTER TOUS ==========
    @PayloadRoot(namespace = NAMESPACE, localPart = "getAllEtudiantsRequest")
    @ResponsePayload
    public GetAllEtudiantsResponse getAll(
            @RequestPayload GetAllEtudiantsRequest request) {

        GetAllEtudiantsResponse response = new GetAllEtudiantsResponse();
        repository.findAll()
                  .forEach(e -> response.getEtudiant().add(toEtudiantType(e)));
        return response;
    }
}