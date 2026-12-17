CREATE database medical;

use medical

CREATE TABLE t_patient(
    id INT PRIMARY KEY,
    nom VARCHAR(50) ,
    prenom VARCHAR(100),
    naissance_date DATE NOT NULL,
    lieu_naissance VARCHAR(50) NOT NULL,
    genre CHAR(1) NOT NULL,
    contact BIGINT,
    cin BIGINT,
    adresse VARCHAR(50),
    CONSTRAINT CHK_GENRE check( genre in ('M','F'))
); 

CREATE TABLE t_medecin(
    id INT AUTO_INCREMENT PRIMARY KEY ,
    nom VARCHAR(50),
    prenom VARCHAR(100),
    genre CHAR(1) NOT NULL,
    date_naissance DATE NOT NULL,
    lieu_naissance VARCHAR(50) NOT NULL
);

CREATE TABLE t_specialite(
    id INT AUTO_INCREMENT PRIMARY KEY ,
    libelle VARCHAR(50) NOT NULL
);

CREATE TABLE medecin_specialite(
    id INT AUTO_INCREMENT PRIMARY KEY , 
    id_medecin INT,
    id_specialite INT ,
    CONSTRAINT fk_medecin
    FOREIGN KEY (id_medecin)
    REFERENCES t_medecin(id),
    CONSTRAINT fk_specialite
    FOREIGN KEY (id_specialite)
    REFERENCES t_specialite(id)
);

insert into t_specialite(libelle) values
('Cancerologue'),
('Pediatre'),
('Dermatologue'),
('Chirurgie Generale'),
('Chirurgie esthetique'),
('Ophltalmologue'),
('Virologue'),
('Dentiste'),
('Gynecologue');