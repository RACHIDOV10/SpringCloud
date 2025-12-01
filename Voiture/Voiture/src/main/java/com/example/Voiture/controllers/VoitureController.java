package com.example.Voiture.controllers;

import com.example.Voiture.entities.Voiture;
import com.example.Voiture.clients.ClientService;
import com.example.Voiture.repositories.VoitureRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/voitures")
public class VoitureController {

    private final VoitureRepository voitureRepository;
    private final ClientService clientService;

    public VoitureController(VoitureRepository voitureRepository, ClientService clientService) {
        this.voitureRepository = voitureRepository;
        this.clientService = clientService;
    }

    @GetMapping
    public List<Voiture> findAll() {
        List<Voiture> voitures = voitureRepository.findAll();
        // Remplir le champ client pour chaque voiture
        voitures.forEach(v -> v.setClient(clientService.clientById(v.getId_client())));
        return voitures;
    }

    @GetMapping("/{id}")
    public Voiture findById(@PathVariable Long id) throws Exception {
        Voiture voiture = voitureRepository.findById(id)
                .orElseThrow(() -> new Exception("Voiture non trouvée"));
        // Remplir le champ client
        voiture.setClient(clientService.clientById(voiture.getId_client()));
        return voiture;
    }
}
