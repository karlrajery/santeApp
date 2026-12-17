CREATE database medical;

use medical

CREATE TABLE t_patient(
    id INT AUTO_INCREMENT PRIMARY KEY,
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

CREATE TABLE etablissement_medical(
    id INT AUTO_INCREMENT PRIMARY KEY,
    libelle VARCHAR(50) NOT NULL
);

CREATE TABLE t_consultation(
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_medecin INT,
    id_patient INT,
    id_etablissement INT,
    date_consultation DATE,
    symptomes TEXT,
    diagnostic TEXT,
    poids DECIMAL(5,2),
    tension_systolique INT,
    tension_diatoliaue INT,
    temperature DECIMAL(5,2),
    battement_coeur DECIMAL(5,2),
    CONSTRAINT fk_med 
    FOREIGN KEY (id_medecin)
    REFERENCES t_medecin(id),
    CONSTRAINT fk_pat 
    FOREIGN KEY (id_patient)
    REFERENCES t_patient(id)
);

INSERT INTO etablissement_medical (libelle) VALUES
('Centre de sante Alasora'),
('Centre de sante Andohalo'),
('Centre de sante Ankadikely Ilafy'),
('Centre Infectiologie Charles Merieux'),
('Centre Medical 67 Hectares'),
('Centre Medical Isotry'),
('CHU Andohatapenaka'),
('CHU Anosiala'),
('CHU Fenoarivo'),
('CHU Gynecologie Obstetrique Befelatanana'),
('CHU Joseph Ravoahangy Andrianavalona'),
('CHU Joseph Raseta Befelatanana'),
('CHU Mere Enfant Tsaralalana'),
('CHU Sante Mentale Anjanamasina'),
('Clinique Aina Henintsoa'),
('Clinique Esperance'),
('Clinique Fidy'),
('Clinique Gyneco Obstetrique Noa'),
('Clinique Imaho'),
('Clinique La Serenite'),
('Clinique Mere Enfant Antsakaviro'),
('Clinique Miadana'),
('Clinique Nathan'),
('Clinique Saint Francois d Assise'),
('Clinique et Maternite d Anosibe'),
('Espace Medical Ambodivona'),
('Health Labo'),
('Hopital Militaire CENHOSOA'),
('Institut Pasteur de Madagascar'),
('Polyclinique d Ilafy');


INSERT INTO t_patient(nom,prenom,naissance_date,lieu_naissance,genre,contact,cin,adresse) VALUES
('Walker' ,'Razafimadimby','2007-03-12','Antananarivo','M',0326523120,123123419689,'Andoharanofotsy,Antananarivo'),
('Amboara','Manuel','2008-03-09','Antananarivo','M',0326523120,123123418689,'Betongolo,Antananarivo'),
('Son','Razafimadimby','2007-06-30','Antananarivo','M',0326523120,123123417689,'Ambatoroka,Antananarivo'),
('Vahatra','Rakotonirina','2008-03-09','Antananarivo','M',0326523120,123123416689,'Andavamamba,Antananarivo'),
('Misaina','HenINTsoa','2008-03-09','Antananarivo','M',0326523120,123123415691,'Ambatoroka,Antananarivo'),
('Aromitia','Mimi','2008-03-09','Antananarivo','F',0326523120,123123414690,'Analakely,Antananarivo'),
('Shania','Andriana','2008-03-09','Antananarivo','F',0326523120,123123413679,'67Ha,Antananarivo'),
('Karl','Theodore','2008-03-09','Antananarivo','M',0326523120,123123412679,'Betongolo,Antananarivo'),
('Dida','Christian','2008-03-09','Antananarivo','M',0326523120,123123412679,'Andoharanofotsy,Antananarivo'),
('Udo','Beau gosse','2008-03-09','Antananarivo','M',0326523120,123123412679,'Ivandry,Antananarivo'),
('Mihaja','Mihaja','2008-03-09','Antananarivo','M',0326523120,123123412679,'Itaosy,Antananarivo'),
('Jessy','Beau gosse','2008-03-09','Antananarivo','M',0326523120,123123412679,'Ampitatafika,Antananarivo'),
('Fanilo','Rakoto','2012-04-18','Antananarivo','M',NULL,NULL,'Ambohimanarina,Antananarivo'),
('Mirana','Rasoa','2014-09-25','Antsirabe','F',NULL,NULL,'Antsirabe');


INSERT INTO t_specialite(libelle) VALUES
('Cancerologue'),
('Pediatre'),
('Dermatologue'),
('Chirurgie Generale'),
('Chirurgie esthetique'),
('Ophltalmologue'),
('Virologue'),
('Dentiste'),
('Gynecologue');


INSERT INTO t_medecin(nom,prenom,genre,date_naissance,lieu_naissance) VALUES
('Rakotoarivelo','Hery','M','1978-05-14','Antananarivo'),
('Andrianarivo','Soa','F','1982-11-02','Antsirabe'),
('Randrianasolo','Tojo','M','1975-01-23','Toamasina'),
('Rasoanaivo','Lalaina','F','1985-07-19','Fianarantsoa'),
('Ravelonarivo','Mamy','M','1980-09-30','Mahajanga'),
('Razanamanana','Voahangy','F','1990-03-08','Antananarivo');


INSERT INTO medecin_specialite(id_medecin,id_specialite) VALUES
(1,2),
(1,3),
(2,9),
(3,4),
(3,5),
(4,1),
(4,7),
(5,8),
(6,6);


INSERT INTO t_consultation(id_medecin,id_patient,id_etablissement,date_consultation,symptomes,diagnostic,poids,tension_systolique,tension_diatoliaue,temperature,battement_coeur) VALUES
(1,13,13,'2026-01-12','Fievre et toux depuis 3 jours','Bronchite virale',38.50,100,65,38.9,102),
(1,14,13,'2026-02-03','Eruption cutanee et demangeaisons','Dermatite allergique',31.20,98,60,36.8,88),
(2,6,10,'2026-02-20','Retard de regles et nausees','Grossesse debutante',54.00,110,70,36.7,78),
(2,7,10,'2026-03-15','Douleurs pelviennes','Infection urinaire',58.30,115,75,37.4,84),
(3,1,11,'2026-04-02','Douleur abdominale aigue','Appendicite',68.00,125,80,38.2,96),
(4,3,7,'2026-05-10','Fatigue persistante et perte de poids','Bilan en cours',72.50,118,76,37.0,74),
(5,2,15,'2026-06-18','Douleur dentaire intense','Carie profonde',65.00,120,78,36.9,80),
(6,4,16,'2026-07-07','Vision floue','Myopie',70.10,122,79,36.6,72),
(1,13,13,'2026-09-21','Controle apres traitement','Guerison complete',39.00,102,66,36.7,90),
(3,5,28,'2026-10-14','Plaie profonde a la main','Suture realisee',75.20,130,85,37.1,92),
(5,8,5,'2026-11-05','Gencives douloureuses','Gingivite',69.40,121,77,36.8,76);
