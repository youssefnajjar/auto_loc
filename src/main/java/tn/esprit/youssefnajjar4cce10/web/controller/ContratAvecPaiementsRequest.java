package tn.esprit.youssefnajjar4cce10.web.controller;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.youssefnajjar4cce10.domain.ModePaiement;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class ContratAvecPaiementsRequest {

    // Données du contrat
    private LocalDate dateSignature;
    private BigDecimal montantTotal;
    private boolean valide;

    // Liste des paiements à créer en cascade
    private List<PaiementRequest> paiements;

    @Getter
    @Setter
    @NoArgsConstructor
    public static class PaiementRequest {
        private BigDecimal montant;
        private LocalDate datePaiement;
        private ModePaiement modePaiement;
    }
}
