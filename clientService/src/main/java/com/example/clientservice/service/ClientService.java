package com.example.clientservice.service;

import com.example.clientservice.entity.Client;
import com.example.clientservice.feign.VoitureClient;
import com.example.clientservice.model.Voiture;
import com.example.clientservice.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClientService {

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private VoitureClient voitureClient;

    public List<Client> findAll() {
        return clientRepository.findAll();
    }

    public Client findById(Long id) throws Exception {
        return clientRepository.findById(id)
                .orElseThrow(() -> new Exception("Client introuvable"));
    }

    public Client save(Client client) {
        return clientRepository.save(client);
    }

    public List<Voiture> findVoituresByClient(Long clientId) {
        return voitureClient.findByClient(clientId);
    }

}
