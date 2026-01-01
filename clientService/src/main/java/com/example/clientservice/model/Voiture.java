package com.example.clientservice.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Voiture {
    private Long id;
    private String marque;
    private String matricule;
    private String model;
    private Long id_client;
}
