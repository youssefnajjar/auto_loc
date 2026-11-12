package tn.esprit.youssefnajjar4cce10.service;

import tn.esprit.youssefnajjar4cce10.domain.Equipement;
import tn.esprit.youssefnajjar4cce10.domain.Vehicule;

import java.util.List;

public interface IVehiculeService {

    Vehicule create(Vehicule vehicule);
    Vehicule findById(Long id);
    List<Vehicule> findAll();
    Vehicule update(Long id, Vehicule vehicule);
    void deleteById(Long id);

    // Affecter un véhicule existant à une agence
    Vehicule assignAgence(Long idVehicule, Long idAgence);

    // Ajouter un équipement existant à un véhicule
    Vehicule assignEquipement(Long idVehicule, Long idEquipement);

    // Retirer un équipement d'un véhicule
    void unassignEquipment(Long idVehicule, Long idEquipement);

    // Créer un véhicule + ses équipements en cascade + l'affecter à une agence
    Vehicule createVehiculeWithEquipementsAndAgence(Vehicule vehicule, List<Equipement> equipements, Long idAgence);

    // Créer un véhicule et l'affecter directement à une agence
    Vehicule addAndAssignAgence(Vehicule vehicule, Long idAgence);
}
