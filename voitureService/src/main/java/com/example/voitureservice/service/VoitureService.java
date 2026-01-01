package com.example.voitureservice.service;

import com.example.voitureservice.entity.Voiture;
import com.example.voitureservice.repository.VoitureRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VoitureService {

    @Autowired
    private VoitureRepository voitureRepository;

    public List<Voiture> findAll() {
        return voitureRepository.findAll();
    }

    public Voiture findById(Long id) throws Exception {
        return voitureRepository.findById(id)
                .orElseThrow(() -> new Exception("Voiture introuvable"));
    }

    public List<Voiture> findByClient(Long clientId) {
        return voitureRepository.findByClient(clientId);
    }

    public Voiture save(Voiture voiture) {
        return voitureRepository.save(voiture);
    }

}
