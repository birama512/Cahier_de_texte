-- Création de la table utilisateur
CREATE TABLE utilisateur (
    id INT PRIMARY KEY AUTO_INCREMENT,
    prenom VARCHAR(50) NOT NULL,
    nom VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    motDePasse VARCHAR(255) NOT NULL,
    role ENUM('enseignant', 'responsable', 'chef_departement') NOT NULL
);

-- Création de la table enseignant
CREATE TABLE enseignant (
    id INT PRIMARY KEY,
    FOREIGN KEY (id) REFERENCES utilisateur(id) ON DELETE CASCADE
);

-- Création de la table responsable
CREATE TABLE responsable (
    id INT PRIMARY KEY,
    FOREIGN KEY (id) REFERENCES utilisateur(id) ON DELETE CASCADE
);

-- Création de la table chef_departement
CREATE TABLE chef_departement (
    id INT PRIMARY KEY,
    FOREIGN KEY (id) REFERENCES utilisateur(id) ON DELETE CASCADE
);

-- Création de la table cours
CREATE TABLE cours (
    id INT PRIMARY KEY AUTO_INCREMENT,
    titre VARCHAR(100) NOT NULL,
    description TEXT,
    enseignant_id INT,
    FOREIGN KEY (enseignant_id) REFERENCES enseignant(id) ON DELETE SET NULL
);

-- Création de la table seance
CREATE TABLE seance (
    id INT PRIMARY KEY AUTO_INCREMENT,
    contenu TEXT NOT NULL,
    date DATE NOT NULL,
    valide BOOLEAN DEFAULT FALSE,
    cours_id INT,
    titre VARCHAR(255) NOT NULL,
    heure VARCHAR(255) NOT NULL,
    FOREIGN KEY (cours_id) REFERENCES cours(id) ON DELETE CASCADE
);

INSERT INTO utilisateur (prenom, nom, email, motDePasse, role) VALUES 
('abdoulaye', 'diallo', 'abdoulaye.diallo@univ-thies.sn', 'abdoulaye2025', 'chef_departement');
