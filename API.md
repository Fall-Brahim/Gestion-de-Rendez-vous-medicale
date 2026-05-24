# API Documentation — Rdv Medical

Base URL : `http://localhost:8080`

> Les endpoints protégés nécessitent un header `Authorization: Bearer <token>`.

---

## Authentification `/api/auth`

| Méthode | Endpoint | Accès | Description |
|---------|----------|-------|-------------|
| POST | `/api/auth/register` | Public | Créer un compte |
| POST | `/api/auth/login` | Public | Se connecter et obtenir un token JWT |

### POST /api/auth/register
```json
{
  "nom": "Dupont",
  "prenom": "Marie",
  "email": "marie@example.com",
  "password": "secret123",
  "role": "PATIENT"
}
```
> `role` accepte : `PATIENT`, `MEDECIN`, `ADMIN`

### POST /api/auth/login
```json
{
  "email": "marie@example.com",
  "password": "secret123"
}
```

**Réponse (200)**
```json
{
  "token": "eyJhbGci...",
  "email": "marie@example.com",
  "nom": "Dupont",
  "prenom": "Marie",
  "role": "PATIENT"
}
```

---

## Rendez-vous `/api/rdv`

| Méthode | Endpoint | Rôle requis | Description |
|---------|----------|-------------|-------------|
| POST | `/api/rdv` | PATIENT | Réserver un RDV |
| GET | `/api/rdv/mes-rdv` | PATIENT | Voir ses propres RDV |
| GET | `/api/rdv/historique` | PATIENT | Historique filtré et trié |
| GET | `/api/rdv/medecin` | MEDECIN | Voir les RDV reçus |
| GET | `/api/rdv/medecin/historique` | MEDECIN | Historique filtré et trié |
| PUT | `/api/rdv/{id}/confirmer` | MEDECIN | Confirmer un RDV |
| PUT | `/api/rdv/{id}/annuler` | PATIENT ou MEDECIN | Annuler un RDV |

### POST /api/rdv
```json
{
  "medecinId": 3,
  "dateHeure": "2026-06-15T10:00:00",
  "motif": "Consultation générale"
}
```

**Réponse (200)**
```json
{
  "id": 1,
  "patientId": 1,
  "patientNom": "Dupont",
  "patientPrenom": "Marie",
  "medecinId": 3,
  "medecinNom": "Ahmed",
  "medecinPrenom": "mokhtar",
  "dateHeure": "2026-06-15T10:00:00",
  "motif": "Consultation générale",
  "statut": "EN_ATTENTE"
}
```

### GET /api/rdv/historique
Paramètres optionnels :
- `statut` : `EN_ATTENTE` | `CONFIRME` | `ANNULE`
- `sort` : `asc` | `desc` (défaut : `desc`)

Exemples :
```
GET /api/rdv/historique
GET /api/rdv/historique?statut=CONFIRME
GET /api/rdv/historique?sort=asc
GET /api/rdv/historique?statut=ANNULE&sort=asc
```

### GET /api/rdv/medecin/historique
Mêmes paramètres que `/api/rdv/historique`.

> `statut` possibles : `EN_ATTENTE`, `CONFIRME`, `ANNULE`

---

## Dashboard Admin `/api/admin`

> Tous ces endpoints nécessitent le rôle `ADMIN`.

| Méthode | Endpoint | Description |
|---------|----------|-------------|
| GET | `/api/admin/users` | Lister tous les utilisateurs |
| DELETE | `/api/admin/users/{id}` | Supprimer un utilisateur |
| GET | `/api/admin/rdv` | Lister tous les rendez-vous |
| GET | `/api/admin/rdv/stats` | Statistiques globales |
| PUT | `/api/admin/rdv/{id}/statut` | Modifier le statut d'un RDV |

### GET /api/admin/users
**Réponse (200)**
```json
[
  { "id": 1, "nom": "Dupont", "prenom": "Marie", "email": "marie@example.com", "role": "PATIENT" },
  { "id": 2, "nom": "Fall", "prenom": "Brahim", "email": "fallbrahim@gmail.com", "role": "ADMIN" },
  { "id": 3, "nom": "Ahmed", "prenom": "mokhtar", "email": "ahmedmokhtar@gmail.com", "role": "MEDECIN" }
]
```

### GET /api/admin/rdv/stats
**Réponse (200)**
```json
{
  "totalUsers": 3,
  "totalPatients": 1,
  "totalMedecins": 1,
  "totalRdv": 1,
  "rdvEnAttente": 0,
  "rdvConfirmes": 0,
  "rdvAnnules": 1
}
```

### PUT /api/admin/rdv/{id}/statut
```json
{
  "statut": "CONFIRME"
}
```

---

## Codes de réponse HTTP

| Code | Signification |
|------|---------------|
| 200 | Succès |
| 204 | Succès sans contenu (DELETE) |
| 400 | Données invalides |
| 401 | Non authentifié (token manquant ou expiré) |
| 403 | Accès interdit (rôle insuffisant) |
| 404 | Ressource introuvable |

---

## Sécurité

- Authentification : **JWT Bearer Token** (validité 24h)
- Chiffrement des mots de passe : **BCrypt**
- Sessions : **Stateless** (aucune session serveur)
