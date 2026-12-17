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


insert INTo t_patient(nom,prenom,naissance_date,lieu_naissance,genre,contact,cin,adresse) values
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
('Jessy','Beau gosse','2008-03-09','Antananarivo','M',0326523120,123123412679,'Ampitatafika,Antananarivo');


insert INTo t_specialite(libelle) values
('Cancerologue'),
('Pediatre'),
('Dermatologue'),
('Chirurgie Generale'),
('Chirurgie esthetique'),
('Ophltalmologue'),
('Virologue'),
('Dentiste'),
('Gynecologue');




