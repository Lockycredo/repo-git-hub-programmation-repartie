package com.example.authentification_service.service;

import com.example.authentification_service.model.Utilisateur;
import com.example.authentification_service.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UtilisateurService {

    private final UtilisateurRepository repo;

    public Utilisateur creer(Utilisateur u) {
        return repo.save(u);
    }

    public boolean existe(String id) {
        return repo.existsById(id);
    }
}
