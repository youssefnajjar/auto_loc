package tn.esprit.youssefnajjar4cce10.web.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.youssefnajjar4cce10.domain.Equipement;
import tn.esprit.youssefnajjar4cce10.domain.Vehicule;
import tn.esprit.youssefnajjar4cce10.service.IVehiculeService;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/vehicules")
@RequiredArgsConstructor
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    // ── CRUD de base ──────────────────────────────────────────────────────────

    @PostMapping
    public ResponseEntity<Vehicule> create(@RequestBody Vehicule vehicule) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vehiculeService.create(vehicule));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vehicule> findById(@PathVariable Long id) {
        return ResponseEntity.ok(vehiculeService.findById(id));
    }

    @GetMapping
    public ResponseEntity<List<Vehicule>> findAll() {
        return ResponseEntity.ok(vehiculeService.findAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Vehicule> update(@PathVariable Long id, @RequestBody Vehicule vehicule) {
        return ResponseEntity.ok(vehiculeService.update(id, vehicule));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        vehiculeService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // ── Associations ──────────────────────────────────────────────────────────

    // Affecter un véhicule existant à une agence existante
    @PutMapping("/{idVehicule}/agence/{idAgence}")
    public ResponseEntity<Vehicule> assignAgence(@PathVariable Long idVehicule,
                                                 @PathVariable Long idAgence) {
        return ResponseEntity.ok(vehiculeService.assignAgence(idVehicule, idAgence));
    }

    // Ajouter un équipement existant à un véhicule existant
    @PutMapping("/{idVehicule}/equipements/{idEquipement}")
    public ResponseEntity<Vehicule> assignEquipement(@PathVariable Long idVehicule,
                                                     @PathVariable Long idEquipement) {
        return ResponseEntity.ok(vehiculeService.assignEquipement(idVehicule, idEquipement));
    }

    // Retirer un équipement d'un véhicule
    @DeleteMapping("/{idVehicule}/equipements/{idEquipement}")
    public ResponseEntity<Void> unassignEquipment(@PathVariable Long idVehicule,
                                                  @PathVariable Long idEquipement) {
        vehiculeService.unassignEquipment(idVehicule, idEquipement);
        return ResponseEntity.noContent().build();
    }

    // ── Méthodes composites ───────────────────────────────────────────────────

    // Créer un nouveau véhicule (sans relations) et l'affecter à une agence
    @PostMapping("/agence/{idAgence}")
    public ResponseEntity<Vehicule> addAndAssignAgence(@RequestBody VehiculeRequest dto,
                                                       @PathVariable Long idAgence) {
        // Conversion DTO → entité
        Vehicule vehicule = toEntity(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(vehiculeService.addAndAssignAgence(vehicule, idAgence));
    }

    // Créer un véhicule + équipements en cascade + l'affecter à une agence
    @PostMapping("/agence/{idAgence}/with-equipements")
    public ResponseEntity<Vehicule> createWithEquipementsAndAgence(
            @RequestBody VehiculeAvecEquipementsRequest request,
            @PathVariable Long idAgence) {

        // Conversion DTO véhicule → entité
        Vehicule vehicule = toEntity(request.getVehicule());

        // Conversion liste de libellés → liste d'entités Equipement
        List<Equipement> equipements = new ArrayList<>();
        if (request.getEquipements() != null) {
            for (String libelle : request.getEquipements()) {
                Equipement eq = new Equipement();
                eq.setLibelle(libelle);
                equipements.add(eq);
            }
        }

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(vehiculeService.createVehiculeWithEquipementsAndAgence(vehicule, equipements, idAgence));
    }

    // ── Helper ────────────────────────────────────────────────────────────────

    private Vehicule toEntity(VehiculeRequest dto) {
        Vehicule v = new Vehicule();
        v.setImmatriculation(dto.getImmatriculation());
        v.setMarque(dto.getMarque());
        v.setModele(dto.getModele());
        v.setCategorie(dto.getCategorie());
        v.setTarifJournalier(dto.getTarifJournalier());
        v.setStatut(dto.getStatut());
        return v;
    }
}
