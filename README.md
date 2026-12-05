# IMMO ATLAS

Application web de gestion des ventes immobilières (projets, biens, clients, réservations, ventes, paiements).

Projet de fin d'année — ISGA, Cycle Ingénieur 1ère année (2025/2026)
Réalisé par **Fatima MOURSI**, encadré par **M. Youness TABII**.

> Le cahier des charges complet est fourni séparément (document PDF).

## Technologies

- **Backend :** Java, Spring Boot, Spring Data JPA, Spring Security
- **Base de données :** MySQL
- **Frontend :** HTML, CSS, JavaScript
- **Outils :** Maven, Git

## Structure

```
src/main/
├── java/com/immobilier/
│   ├── config/        sécurité et initialisation
│   ├── controller/    API REST
│   ├── entity/        entités JPA
│   ├── repository/    accès aux données
│   └── service/       logique métier
└── resources/
    ├── application.properties
    └── static/        pages web (HTML, CSS, JS)
```

## Lancer le projet

**Prérequis :** Java 17+, MySQL démarré, Maven (ou `mvnw`).

1. Cloner le dépôt :
   ```bash
   git clone https://github.com/fatima-moursi/ImmoAtlasPFA.git
   ```
2. Créer une base vide dans MySQL :
   ```sql
   CREATE DATABASE gestion_vente_immobiliere;
   ```
3. Dans `src/main/resources/application.properties`, renseigner le mot de passe MySQL :
   ```properties
   spring.datasource.username=root
   spring.datasource.password=VOTRE_MOT_DE_PASSE
   ```
4. Lancer l'application (bouton **Run** de l'IDE, ou `./mvnw spring-boot:run`).
   Les tables sont créées automatiquement au premier démarrage.
5. Ouvrir <http://localhost:8080>

## Compte par défaut

| Email | Mot de passe |
|---|---|
| `admin@immoatlas.ma` | `admin123` |


