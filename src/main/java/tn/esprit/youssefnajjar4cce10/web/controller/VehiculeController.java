package tn.esprit.youssefnajjar4cce10.web.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.youssefnajjar4cce10.domain.CategorieVehicule;
import tn.esprit.youssefnajjar4cce10.domain.Equipement;
import tn.esprit.youssefnajjar4cce10.domain.StatutVehicule;
import tn.esprit.youssefnajjar4cce10.domain.Vehicule;
import tn.esprit.youssefnajjar4cce10.service.IVehiculeService;
import tn.esprit.youssefnajjar4cce10.web.dto.NbVehiculesAgenceDTO;
import tn.esprit.youssefnajjar4cce10.web.dto.VehiculeRequestDTO;
import tn.esprit.youssefnajjar4cce10.web.dto.VehiculeResponseDTO;
import tn.esprit.youssefnajjar4cce10.web.dto.VehiculeResumeDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/vehicules")
@RequiredArgsConstructor
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    // ── CRUD DTO ──────────────────────────────────────────────────────────────

    @PostMapping
    public ResponseEntity<VehiculeResponseDTO> create(@Valid @RequestBody VehiculeRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vehiculeService.create(dto));
    }

    @GetMapping("/{id}")
    public VehiculeResponseDTO findById(@PathVariable Long id) {
        return vehiculeService.findById(id);
    }

    @GetMapping
    public List<VehiculeResumeDTO> findAll() {
        return vehiculeService.findAll();
    }

    // ── Legacy entity operations ──────────────────────────────────────────────

    @PutMapping("/{id}")
    public ResponseEntity<Vehicule> update(@PathVariable Long id, @RequestBody Vehicule vehicule) {
        return ResponseEntity.ok(vehiculeService.update(id, vehicule));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        vehiculeService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{idVehicule}/agence/{idAgence}")
    public ResponseEntity<Vehicule> assignAgence(@PathVariable Long idVehicule,
                                                 @PathVariable Long idAgence) {
        return ResponseEntity.ok(vehiculeService.assignAgence(idVehicule, idAgence));
    }

    @PutMapping("/{idVehicule}/equipements/{idEquipement}")
    public ResponseEntity<Vehicule> assignEquipement(@PathVariable Long idVehicule,
                                                     @PathVariable Long idEquipement) {
        return ResponseEntity.ok(vehiculeService.assignEquipement(idVehicule, idEquipement));
    }

    @DeleteMapping("/{idVehicule}/equipements/{idEquipement}")
    public ResponseEntity<Void> unassignEquipment(@PathVariable Long idVehicule,
                                                  @PathVariable Long idEquipement) {
        vehiculeService.unassignEquipment(idVehicule, idEquipement);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/agence/{idAgence}")
    public ResponseEntity<Vehicule> addAndAssignAgence(@RequestBody VehiculeRequest dto,
                                                       @PathVariable Long idAgence) {
        Vehicule vehicule = toEntity(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(vehiculeService.addAndAssignAgence(vehicule, idAgence));
    }

    @PostMapping("/agence/{idAgence}/with-equipements")
    public ResponseEntity<Vehicule> createWithEquipementsAndAgence(
            @RequestBody VehiculeAvecEquipementsRequest request,
            @PathVariable Long idAgence) {
        Vehicule vehicule = toEntity(request.getVehicule());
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

    // ── Keywords K1–K10 ───────────────────────────────────────────────────────

    @GetMapping("/recherche/marque/{marque}")
    public List<VehiculeResumeDTO> findByMarque(@PathVariable String marque) {
        return vehiculeService.findByMarque(marque);
    }

    @GetMapping("/recherche/categorie/{categorie}/statut/{statut}")
    public List<VehiculeResumeDTO> findByCategorieAndStatut(@PathVariable CategorieVehicule categorie,
                                                             @PathVariable StatutVehicule statut) {
        return vehiculeService.findByCategorieAndStatut(categorie, statut);
    }

    @GetMapping("/recherche/tarif/{min}/{max}")
    public List<VehiculeResumeDTO> findByTarifBetween(@PathVariable BigDecimal min,
                                                       @PathVariable BigDecimal max) {
        return vehiculeService.findByTarifBetween(min, max);
    }

    @GetMapping("/recherche/modele/{motCle}")
    public List<VehiculeResumeDTO> findByModele(@PathVariable String motCle) {
        return vehiculeService.findByModeleContaining(motCle);
    }

    @GetMapping("/recherche/top3")
    public List<VehiculeResumeDTO> findTop3Cheap() {
        return vehiculeService.findTop3Cheap();
    }

    @GetMapping("/recherche/agence/{agenceId}")
    public List<VehiculeResumeDTO> findByAgence(@PathVariable Long agenceId) {
        return vehiculeService.findByAgence(agenceId);
    }

    @GetMapping("/recherche/sans-agence")
    public List<VehiculeResumeDTO> findSansAgence() {
        return vehiculeService.findSansAgence();
    }

    @GetMapping("/recherche/statut/{statut}/count")
    public long countByStatut(@PathVariable StatutVehicule statut) {
        return vehiculeService.countByStatut(statut);
    }

    // ── Jointures J1–J8 ───────────────────────────────────────────────────────

    @GetMapping("/ville/{ville}")
    public List<VehiculeResumeDTO> findByVille(@PathVariable String ville) {
        return vehiculeService.findByVille(ville);
    }

    @GetMapping("/equipement/{libelle}")
    public List<VehiculeResumeDTO> findByEquipement(@PathVariable String libelle) {
        return vehiculeService.findByEquipement(libelle);
    }

    @GetMapping("/min-equipements/{n}")
    public List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(@PathVariable long n) {
        return vehiculeService.findAvecAuMoinsNEquipements(n);
    }

    @GetMapping("/client/{clientId}/reserves")
    public List<VehiculeResumeDTO> findReservesParClient(@PathVariable Long clientId) {
        return vehiculeService.findReservesParClient(clientId);
    }

    @GetMapping("/jamais-reserves")
    public List<VehiculeResumeDTO> findJamaisReserves() {
        return vehiculeService.findJamaisReserves();
    }

    @GetMapping("/maintenance/{date}")
    public List<VehiculeResumeDTO> findEnMaintenanceLe(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return vehiculeService.findEnMaintenanceLe(date);
    }

    @GetMapping("/stats/par-agence")
    public List<NbVehiculesAgenceDTO> compterParAgence() {
        return vehiculeService.compterParAgence();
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
