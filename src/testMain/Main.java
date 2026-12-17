package testMain;


import model.*;

import java.util.Date;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args){
        Specialite specialite = new Specialite();
        specialite.setId(10);
        specialite.setLibelle("Cardiologie");

        List<Specialite> specialites = new ArrayList<>();
        specialites.add(specialite);

        EtablissementMedical etablissement = new EtablissementMedical();
        etablissement.setId(1);
        try {
            etablissement.findById();
        } catch (Exception e) {
            System.out.println("Erreur lors de la récupération de l'établissement : " + e.getMessage());
            e.printStackTrace();
        }

        Medecin medecin = new Medecin();
        medecin.setId(1);
        medecin.setNom("Walker");
        medecin.setPrenom("John");
        medecin.setSpe(specialites);   
        medecin.setGenre("F");
        medecin.setDateNaissance(new Date("1980/05/15"));
        medecin.setLieuNaissance("New York");

        Patient patient = new Patient();
        patient.setId(1);
        patient.setNom("Doe");
        patient.setPrenom("Jane");  
        patient.setDatenaissance(new Date("1990/08/20"));
        patient.setLieuNaissance("Los Angeles");
        patient.setGenre("F");
        patient.setContact(123456789L);
        patient.setCin(987654321L);
        patient.setAdresse("123 Main St, Los Angeles, CA");

        Consultation consultation = new Consultation();
        consultation.setMedecin(medecin);
        consultation.setPatient(patient);
        consultation.setEtablissement(etablissement);
        consultation.setDateConsultation(new java.util.Date());
        consultation.setPoids(70.5);
        consultation.setTemperatures(36.5);
        consultation.setTensionSystolique(120);
        consultation.setTensionDiastolique(80);
        consultation.setSymptomes("Douleur thoracique");
        consultation.setDiagnostic("Angine de poitrine");
        consultation.setBattementCoeur(88);

        try {
            specialite.save();
            medecin.save();
            patient.save();
            consultation.save();
            System.out.println("Consultation enregistrée avec succès !");
        } catch (Exception e) {
            System.out.println("Erreur lors de l'enregistrement de la consultation : " + e.getMessage());
            e.printStackTrace();
        }
    }
}

