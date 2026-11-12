# Compte Rendu — Atelier 5 : Couche Web REST & Swagger UI

**Projet :** AutoLoc — Gestion de location de véhicules  
**Étudiant :** Youssef Najjar — 4CCE10  
**Dépôt Git :** https://github.com/youssefnajjar/auto_loc  
**Date :** Novembre 2026

---

## 1. Objectif

Mettre en place la couche Web REST (package `web.controller`) en s'appuyant sur la couche
Service de l'Atelier 4. Exposer les endpoints via Swagger UI (SpringDoc OpenAPI 3).

---

## 2. Architecture mise en place

```
Postman / Swagger UI
        │
        ▼
  @RestController  (web.controller)
        │  injecte
        ▼
  I…Service  (interface)
        │  implémentée par
        ▼
  …ServiceImpl  (@Service)
        │  injecte
        ▼
  I…Repository  (Spring Data JPA)
        │
        ▼
  MySQL — base auto_loc
```

---

## 3. Contrôleurs créés

| Contrôleur | Mapping de base | Méthodes |
|---|---|---|
| `AgenceController` | `/api/agences` | CRUD complet |
| `EmployeController` | `/api/employes` | CRUD complet |
| `VehiculeController` | `/api/vehicules` | CRUD + assignAgence + assignEquipement + with-equipements |
| `EquipementController` | `/api/equipements` | CRUD complet |
| `ClientController` | `/api/clients` | CRUD complet |
| `ReservationController` | `/api/reservations` | CRUD complet |
| `ContratController` | `/api/contrats` | CRUD + with-paiements |
| `PaiementController` | `/api/paiements` | Lecture seule (findById, findAll) |
| `MaintenanceController` | `/api/maintenances` | CRUD complet |

---

## 4. Captures Swagger UI

### 4.1 — Contrats Controller

Les endpoints du contrôleur `Contrats` tels qu'affichés dans Swagger UI :

- `GET    /api/contrats/{id}` — Récupérer un contrat par son identifiant  
- `PUT    /api/contrats/{id}` — Modifier un contrat existant  
- `DELETE /api/contrats/{id}` — Supprimer un contrat par son identifiant  
- `GET    /api/contrats` — Lister tous les contrats  
- `POST   /api/contrats` — Créer un nouveau contrat  
- `POST   /api/contrats/with-paiements` — Créer un contrat avec ses paiements en cascade  

> *Capture : section "Contrats — Gestion des contrats de location" dans Swagger UI*

---

### 4.2 — Véhicule Controller

Les endpoints du contrôleur `vehicule-controller` tels qu'affichés dans Swagger UI :

- `GET    /api/vehicules/{id}`
- `PUT    /api/vehicules/{id}`
- `DELETE /api/vehicules/{id}`
- `PUT    /api/vehicules/{idVehicule}/equipements/{idEquipement}` — Ajouter un équipement
- `DELETE /api/vehicules/{idVehicule}/equipements/{idEquipement}` — Retirer un équipement
- `PUT    /api/vehicules/{idVehicule}/agence/{idAgence}` — Affecter à une agence
- `GET    /api/vehicules`
- `POST   /api/vehicules`
- `POST   /api/vehicules/agence/{idAgence}` — Créer et affecter à une agence
- `POST   /api/vehicules/agence/{idAgence}/with-equipements` — Créer avec équipements en cascade

> *Capture : section "vehicule-controller" dans Swagger UI*

---

### 4.3 — Test POST /api/vehicules/agence/{idAgence} — 201 Created

Test réussi dans Swagger UI :

- **Méthode :** `POST`
- **URL :** `http://localhost:8082/api/vehicules/agence/1`
- **Body envoyé :**
```json
{
  "immatriculation": "TN-123-AB",
  "marque": "Renault",
  "modele": "Clio",
  "categorie": "CITADINE",
  "tarifJournalier": 50.00,
  "statut": "DISPONIBLE"
}
```
- **Réponse :** `201 Created` ✅

> *Capture : réponse 201 Created dans Swagger UI — véhicule créé et affecté à l'agence 1*

---

## 5. Méthodes avancées implémentées

### 5.1 `addAndAssignAgence(Vehicule vehicule, Long idAgence)`
Crée un nouveau véhicule et l'affecte directement à une agence existante en un seul appel.

### 5.2 `createVehiculeWithEquipementsAndAgence(Vehicule, List<Equipement>, Long idAgence)`
Crée un véhicule, persiste ses équipements **en cascade** (`CascadeType.PERSIST`) et l'affecte
à une agence — tout en un seul `save()`.

**Body Swagger :**
```json
{
  "vehicule": {
    "immatriculation": "TN-456-CD",
    "marque": "Peugeot",
    "modele": "308",
    "categorie": "BERLINE",
    "tarifJournalier": 70.00,
    "statut": "DISPONIBLE"
  },
  "equipements": ["GPS", "Siège bébé", "Climatisation"]
}
```

### 5.3 `addWithPaiements(Contrat contrat)`
Crée un contrat avec ses paiements **en cascade** (`CascadeType.ALL` déjà présent sur
`Contrat.paiements`). Chaque paiement est automatiquement lié au contrat.

**Body Swagger :**
```json
{
  "dateSignature": "2026-11-12",
  "montantTotal": 500.00,
  "valide": true,
  "paiements": [
    { "montant": 250.00, "datePaiement": "2026-11-12", "modePaiement": "CARTE" },
    { "montant": 250.00, "datePaiement": "2026-12-12", "modePaiement": "VIREMENT" }
  ]
}
```

---

## 6. Gestion des erreurs

Un `@RestControllerAdvice` global (`GlobalExceptionHandler`) intercepte :

| Exception | Code HTTP | Exemple de message |
|---|---|---|
| `ResourceNotFoundException` | `404 Not Found` | `"Contrat introuvable avec l'identifiant 1"` |
| `IllegalArgumentException` | `400 Bad Request` | `"Le montant total ne peut pas être négatif"` |

---

## 7. Configuration Swagger

```properties
springdoc.swagger-ui.path=/swagger-ui.html
springdoc.api-docs.path=/api-docs
```

**URL d'accès :** `http://localhost:8082/swagger-ui/index.html`

---

## 8. Lien Git

**Dépôt :** https://github.com/youssefnajjar/auto_loc  
**Branche :** `main`  
**Commit :** `transactional edit`
