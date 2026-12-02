package tn.esprit.youssefnajjar4cce10.service;

import tn.esprit.youssefnajjar4cce10.domain.CategorieVehicule;
import tn.esprit.youssefnajjar4cce10.domain.Equipement;
import tn.esprit.youssefnajjar4cce10.domain.StatutVehicule;
import tn.esprit.youssefnajjar4cce10.domain.Vehicule;
import tn.esprit.youssefnajjar4cce10.web.dto.NbVehiculesAgenceDTO;
import tn.esprit.youssefnajjar4cce10.web.dto.VehiculeRequestDTO;
import tn.esprit.youssefnajjar4cce10.web.dto.VehiculeResponseDTO;
import tn.esprit.youssefnajjar4cce10.web.dto.VehiculeResumeDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface IVehiculeService {

    // ── DTO-based CRUD ────────────────────────────────────────────────────────
    VehiculeResponseDTO create(VehiculeRequestDTO dto);
    VehiculeResponseDTO findById(Long id);
    List<VehiculeResumeDTO> findAll();

    // ── Legacy entity-based operations (kept for other controllers) ───────────
    Vehicule update(Long id, Vehicule vehicule);
    void deleteById(Long id);
    Vehicule assignAgence(Long idVehicule, Long idAgence);
    Vehicule assignEquipement(Long idVehicule, Long idEquipement);
    void unassignEquipment(Long idVehicule, Long idEquipement);
    Vehicule createVehiculeWithEquipementsAndAgence(Vehicule vehicule, List<Equipement> equipements, Long idAgence);
    Vehicule addAndAssignAgence(Vehicule vehicule, Long idAgence);

    // ── Keywords (K1–K10) ─────────────────────────────────────────────────────
    List<VehiculeResumeDTO> findByMarque(String marque);
    List<VehiculeResumeDTO> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut);
    List<VehiculeResumeDTO> findByTarifBetween(BigDecimal min, BigDecimal max);
    List<VehiculeResumeDTO> findByModeleContaining(String motCle);
    List<VehiculeResumeDTO> findByCategorieIn(List<CategorieVehicule> categories);
    boolean existsByImmatriculation(String immatriculation);
    long countByStatut(StatutVehicule statut);
    List<VehiculeResumeDTO> findTop3Cheap();
    List<VehiculeResumeDTO> findByAgence(Long agenceId);
    List<VehiculeResumeDTO> findSansAgence();

    // ── Jointures (J1–J8) ─────────────────────────────────────────────────────
    List<VehiculeResumeDTO> findByVille(String ville);
    List<VehiculeResumeDTO> findByEquipement(String libelle);
    List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(long n);
    List<VehiculeResumeDTO> findReservesParClient(Long clientId);
    List<VehiculeResumeDTO> findJamaisReserves();
    List<VehiculeResumeDTO> findEnMaintenanceLe(LocalDate date);
    List<NbVehiculesAgenceDTO> compterParAgence();
}
