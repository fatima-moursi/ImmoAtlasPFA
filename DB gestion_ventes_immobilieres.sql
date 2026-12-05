CREATE DATABASE gestion_vente_immobiliere;
USE gestion_vente_immobiliere;
CREATE TABLE UTILISATEUR (
    id_utilisateur INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    prenom VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    mot_de_passe VARCHAR(255) NOT NULL,
    role ENUM('admin', 'commercial') NOT NULL,
    statut ENUM('actif', 'inactif') DEFAULT 'actif',
    date_creation DATETIME DEFAULT CURRENT_TIMESTAMP
) ;
CREATE TABLE PROJET (
    id_projet INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(150) NOT NULL,
    description TEXT,
    adresse VARCHAR(255),
    ville VARCHAR(100),
    date_debut DATE,
    date_livraison DATE,
    statut ENUM('en_cours', 'livre', 'annule') DEFAULT 'en_cours',
    id_utilisateur INT NOT NULL,
    CONSTRAINT fk_projet_utilisateur
        FOREIGN KEY (id_utilisateur) REFERENCES UTILISATEUR(id_utilisateur)
        ON UPDATE CASCADE ON DELETE RESTRICT
);

CREATE TABLE BIEN (
    id_bien INT AUTO_INCREMENT PRIMARY KEY,
    reference VARCHAR(50) NOT NULL UNIQUE,
    type ENUM('appartement', 'villa', 'studio', 'duplex', 'local', 'terrain') NOT NULL,
    surface DECIMAL(10,2),
    prix DECIMAL(15,2) NOT NULL,
    etage INT,
    statut ENUM('disponible', 'reserve', 'vendu', 'indisponible') DEFAULT 'disponible',
    description TEXT,
    id_projet INT NOT NULL,
    CONSTRAINT fk_bien_projet
        FOREIGN KEY (id_projet) REFERENCES PROJET(id_projet)
        ON UPDATE CASCADE ON DELETE RESTRICT
);

CREATE TABLE CLIENT (
    id_client INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    prenom VARCHAR(100) NOT NULL,
    telephone VARCHAR(20),
    email VARCHAR(150),
    adresse VARCHAR(255),
    cin VARCHAR(20) UNIQUE,
    date_creation DATETIME DEFAULT CURRENT_TIMESTAMP,
    statut ENUM('actif', 'inactif') DEFAULT 'actif',
    id_utilisateur INT NOT NULL,
    CONSTRAINT fk_client_utilisateur
        FOREIGN KEY (id_utilisateur) REFERENCES UTILISATEUR(id_utilisateur)
        ON UPDATE CASCADE ON DELETE RESTRICT
) ;

CREATE TABLE RESERVATION (
    id_reservation INT AUTO_INCREMENT PRIMARY KEY,
    date_reservation DATETIME DEFAULT CURRENT_TIMESTAMP,
    statut ENUM('en_attente', 'confirmee', 'annulee', 'expiree') DEFAULT 'en_attente',
    montant_reservation DECIMAL(15,2) NOT NULL,
    duree_validite INT COMMENT 'Durée en jours',
    id_client INT NOT NULL,
    id_bien INT NOT NULL,
    CONSTRAINT fk_reservation_client
        FOREIGN KEY (id_client) REFERENCES CLIENT(id_client)
        ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT fk_reservation_bien
        FOREIGN KEY (id_bien) REFERENCES BIEN(id_bien)
        ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT uc_bien_reserve UNIQUE (id_bien, statut)
) ;

CREATE TABLE VENTE (
    id_vente INT AUTO_INCREMENT PRIMARY KEY,
    date_vente DATETIME DEFAULT CURRENT_TIMESTAMP,
    prix_vente DECIMAL(15,2) NOT NULL,
    statut ENUM('en_cours', 'terminee', 'annulee') DEFAULT 'en_cours',
    mode_paiement ENUM('cash', 'virement', 'cheque', 'financement') NOT NULL,
    id_bien INT NOT NULL UNIQUE,
    CONSTRAINT fk_vente_bien
        FOREIGN KEY (id_bien) REFERENCES BIEN(id_bien)
        ON UPDATE CASCADE ON DELETE RESTRICT
) ;
CREATE TABLE REALISER (
    id_client INT NOT NULL,
    id_vente INT NOT NULL,
    PRIMARY KEY (id_client, id_vente),
    CONSTRAINT fk_realiser_client
        FOREIGN KEY (id_client) REFERENCES CLIENT(id_client)
        ON UPDATE CASCADE ON DELETE RESTRICT,
    CONSTRAINT fk_realiser_vente
        FOREIGN KEY (id_vente) REFERENCES VENTE(id_vente)
        ON UPDATE CASCADE ON DELETE RESTRICT
) ;

CREATE TABLE PAIEMENT (
    id_paiement INT AUTO_INCREMENT PRIMARY KEY,
    date_paiement DATETIME DEFAULT CURRENT_TIMESTAMP,
    montant DECIMAL(15,2) NOT NULL,
    mode_paiement ENUM('cash', 'virement', 'cheque', 'financement') NOT NULL,
    statut ENUM('en_attente', 'valide', 'rejete') DEFAULT 'en_attente',
    id_vente INT NOT NULL,
    CONSTRAINT fk_paiement_vente
        FOREIGN KEY (id_vente) REFERENCES VENTE(id_vente)
        ON UPDATE CASCADE ON DELETE RESTRICT
) ;

