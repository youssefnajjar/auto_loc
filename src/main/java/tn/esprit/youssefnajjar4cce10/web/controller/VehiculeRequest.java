package tn.esprit.youssefnajjar4cce10.web.controller;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.youssefnajjar4cce10.domain.CategorieVehicule;
import tn.esprit.youssefnajjar4cce10.domain.StatutVehicule;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
public class VehiculeRequest {
    private String immatriculation;
    private String marque;
    private String modele;
    private CategorieVehicule categorie;
    private BigDecimal tarifJournalier;
    private StatutVehicule statut;
}
