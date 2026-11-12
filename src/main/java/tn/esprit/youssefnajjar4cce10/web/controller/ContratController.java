package tn.esprit.youssefnajjar4cce10.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.youssefnajjar4cce10.domain.Contrat;
import tn.esprit.youssefnajjar4cce10.service.IContratService;

import java.util.List;

@RestController
@RequestMapping("/api/contrats")
@RequiredArgsConstructor
@Tag(name = "Contrats", description = "Gestion des contrats de location")
public class ContratController {

    private final IContratService contratService;

    @Operation(summary = "Créer un nouveau contrat")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Contrat créé avec succès"),
            @ApiResponse(responseCode = "400", description = "Données invalides (identifiant non null ou montant négatif)")
    })
    @PostMapping
    public ResponseEntity<Contrat> create(@RequestBody Contrat contrat) {
        return ResponseEntity.status(HttpStatus.CREATED).body(contratService.create(contrat));
    }

    @Operation(summary = "Récupérer un contrat par son identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Contrat trouvé"),
            @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Contrat> findById(
            @Parameter(description = "Identifiant du contrat") @PathVariable Long id) {
        return ResponseEntity.ok(contratService.findById(id));
    }

    @Operation(summary = "Lister tous les contrats")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Liste des contrats retournée")
    })
    @GetMapping
    public ResponseEntity<List<Contrat>> findAll() {
        return ResponseEntity.ok(contratService.findAll());
    }

    @Operation(summary = "Modifier un contrat existant")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Contrat modifié avec succès"),
            @ApiResponse(responseCode = "400", description = "Données invalides (montant négatif)"),
            @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    })
    @PutMapping("/{id}")
    public ResponseEntity<Contrat> update(
            @Parameter(description = "Identifiant du contrat") @PathVariable Long id,
            @RequestBody Contrat contrat) {
        return ResponseEntity.ok(contratService.update(id, contrat));
    }

    @Operation(summary = "Supprimer un contrat par son identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Contrat supprimé avec succès"),
            @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(
            @Parameter(description = "Identifiant du contrat") @PathVariable Long id) {
        contratService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Créer un contrat avec ses paiements en cascade")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Contrat et paiements créés avec succès"),
            @ApiResponse(responseCode = "400", description = "Données invalides (montant négatif)")
    })
    @PostMapping("/with-paiements")
    public ResponseEntity<Contrat> addWithPaiements(
            @RequestBody ContratAvecPaiementsRequest request) {

        // Construction du Contrat depuis le DTO
        Contrat contrat = new Contrat();
        contrat.setDateSignature(request.getDateSignature());
        contrat.setMontantTotal(request.getMontantTotal());
        contrat.setValide(request.isValide());

        // Construction des Paiements depuis le DTO
        if (request.getPaiements() != null) {
            request.getPaiements().forEach(p -> {
                tn.esprit.youssefnajjar4cce10.domain.Paiement paiement =
                        new tn.esprit.youssefnajjar4cce10.domain.Paiement();
                paiement.setMontant(p.getMontant());
                paiement.setDatePaiement(p.getDatePaiement());
                paiement.setModePaiement(p.getModePaiement());
                contrat.getPaiements().add(paiement);
            });
        }

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(contratService.addWithPaiements(contrat));
    }
}
