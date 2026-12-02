package tn.esprit.youssefnajjar4cce10.web.dto;

import tn.esprit.youssefnajjar4cce10.domain.CategorieVehicule;
import tn.esprit.youssefnajjar4cce10.domain.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;

public record VehiculeResponseDTO(
        Long id,
        String immatriculation,
        String marque,
        String modele,
        CategorieVehicule categorie,
        BigDecimal tarifJournalier,
        StatutVehicule statut,
        String nomAgence,
        List<String> equipements
) {}
