package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import java.util.Date;

import util.UtilDb;

public class Consultation {
    private int id;
    private Medecin medecin;
    private Patient patient;
    private EtablissementMedical etablissement;
    private Date DateConsultation;
    private double poids;
    private int tensionSystolique;
    private int tensionDiastolique;
    private String symptomes;
    private String diagnostic;
    private double battementCoeur;
    private double temperatures;


    public int getId(){
        return this.id;
    }
    public void setId(int id){
        this.id = id;
    }
    public double getTemperatures() {
        return this.temperatures;
    }
    public void setTemperatures(double temperatures) {
        this.temperatures = temperatures;
    }
    public Medecin getMedecin() {
        return this.medecin;
    }
    public void setMedecin(Medecin medecin) {
        this.medecin = medecin;
    }
    public Patient getPatient() {
        return this.patient;
    }
    public void setPatient(Patient patient) {
        this.patient = patient;
    }
    public EtablissementMedical getEtablissement() {
        return this.etablissement;
    }
    public void setEtablissement(EtablissementMedical etablissement) {
        this.etablissement = etablissement;
    }
    public Date getDateConsultation() {
        return this.DateConsultation;
    }
    public void setDateConsultation(Date DateConsultation) {
        this.DateConsultation = DateConsultation;
    }
    public double getPoids() {
        return this.poids;
    }
    public void setPoids(double poids) {
        this.poids = poids;
    }
    public int getTensionSystolique() {
        return this.tensionSystolique;
    }
    public void setTensionSystolique(int tensionSystolique) {
        this.tensionSystolique = tensionSystolique;
    }
    public int getTensionDiastolique() {
        return this.tensionDiastolique;
    }
    public void setTensionDiastolique(int tensionDiastolique) {
        this.tensionDiastolique = tensionDiastolique;
    }
    public String getSymptomes() {
        return this.symptomes;
    }
    public void setSymptomes(String symptomes) {
        this.symptomes = symptomes;
    }
    public String getDiagnostic() {
        return this.diagnostic;
    }
    public void setDiagnostic(String diagnostic) {
        this.diagnostic = diagnostic;
    }
    public double getBattementCoeur() {
        return this.battementCoeur;
    }
    public void setBattementCoeur(double battementCoeur) {
        this.battementCoeur = battementCoeur;
    }

    public Consultation(Medecin medecin, Patient patient, EtablissementMedical etablissement, Date DateConsultation, double poids, int tensionSystolique, int tensionDiastolique, String symptomes, String diagnostic, double battementCoeur) {
        this.medecin = medecin;
        this.patient = patient;
        this.etablissement = etablissement;
        this.DateConsultation = DateConsultation;
        this.poids = poids;
        this.tensionSystolique = tensionSystolique;
        this.tensionDiastolique = tensionDiastolique;
        this.symptomes = symptomes;
        this.diagnostic = diagnostic;
        this.battementCoeur = battementCoeur;
    }

    public Consultation() {
    }

    public void save() throws Exception {
        Connection conn = null;
        PreparedStatement p = null;
        String sql = "INSERT INTO t_consultation (id_medecin, id_patient, id_etablissement, date_consultation, poids, tension_systolique, tension_diatoliaue, symptomes, diagnostic, battement_coeur , temperature) "
        + " VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ? ,? )";

        try {
            conn = UtilDb.getConn();
            p = conn.prepareStatement(sql);
            p.setInt(1, getMedecin().getId());
            p.setInt(2, getPatient().getId());
            p.setInt(3, getEtablissement().getId());
            p.setDate(4, new java.sql.Date(getDateConsultation().getTime()));
            p.setDouble(5, getPoids());
            p.setInt(6, getTensionSystolique());
            p.setInt(7, getTensionDiastolique());
            p.setString(8, getSymptomes());
            p.setString(9, getDiagnostic());
            p.setDouble(10, getBattementCoeur());
            p.setDouble(11, getTemperatures());

            p.executeUpdate();

            conn.commit();
        } catch (Exception e) {
            try {
                if (conn != null) {
                    conn.rollback();
                }
            } catch (Exception ex) {
                System.out.println("Erreur rollback : " + ex.getMessage());
                throw ex;
            }
            throw e;
        }
        finally {
            try {
                if (p != null) {
                    p.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (Exception e) {
                System.out.println("Erreur fermeture : " + e.getMessage());
                throw e;
            }
        }
    }

    public Consultation findById() throws Exception{
        Consultation c = new Consultation();
                String sql = "SELECT c.*, m.nom AS med_nom, m.prenom AS med_prenom, p.nom AS pat_nom, p.prenom AS pat_prenom, e.libelle AS etab_libelle "
                    + "FROM t_consultation c "
                    + "JOIN t_medecin m ON m.id = c.id_medecin "
                    + "JOIN t_patient p ON p.id = c.id_patient "
                    + "JOIN etablissement_medical e ON e.id = c.id_etablissement "
                    + "WHERE c.id = ? ";
        try (Connection conn = UtilDb.getConn();
                PreparedStatement ps = conn.prepareStatement(sql)){
                    ps.setInt(1, getId());
                    try (ResultSet rs = ps.executeQuery()) {
                        if(rs.next()){
                            Medecin m = new Medecin(rs.getInt("id_medecin"));
                            m.setNom(rs.getString("med_nom"));
                            m.setPrenom(rs.getString("med_prenom"));

                            Patient pat = new Patient(rs.getInt("id_patient"));
                            pat.setNom(rs.getString("pat_nom"));
                            pat.setPrenom(rs.getString("pat_prenom"));

                            c.setId(rs.getInt("id"));
                            c.setMedecin(m);
                            c.setPatient(pat);
                            c.setEtablissement(new EtablissementMedical(
                                    rs.getInt("id_etablissement"), rs.getString("etab_libelle")));
                            c.setDateConsultation(rs.getDate("date_consultation"));
                            c.setPoids(rs.getDouble("poids"));
                            c.setTensionSystolique(rs.getInt("tension_systolique"));
                            c.setTensionDiastolique(rs.getInt("tension_diatoliaue"));
                            c.setSymptomes(rs.getString("symptomes"));
                            c.setDiagnostic(rs.getString("diagnostic"));
                            c.setBattementCoeur(rs.getDouble("battement_coeur"));
                            c.setTemperatures(rs.getDouble("temperature"));
                        }
                    }
        } catch (Exception e) {
            throw e;
        }
        return c;
    }

    public static List<Consultation> findByPatient(Patient pat) throws Exception {
        List<Consultation> liste = new ArrayList<>();
        String sql = "SELECT c.*, m.nom AS med_nom, m.prenom AS med_prenom, e.libelle AS etab_libelle "
                    + "FROM t_consultation c "
                    + "JOIN t_medecin m ON m.id = c.id_medecin "
                    + "JOIN etablissement_medical e ON e.id = c.id_etablissement "
                    + "WHERE c.id_patient = ? ORDER BY c.date_consultation DESC";
        try (Connection conn = UtilDb.getConn();
            PreparedStatement p = conn.prepareStatement(sql)) {
            p.setInt(1, pat.getId());
            try (ResultSet rs = p.executeQuery()) {
                while (rs.next()) {
                    Medecin m = new Medecin(rs.getInt("id_medecin"));
                    m.setNom(rs.getString("med_nom"));
                    m.setPrenom(rs.getString("med_prenom"));

                    Consultation c = new Consultation();
                    c.setId(rs.getInt("id"));
                    c.setMedecin(m);
                    c.setEtablissement(new EtablissementMedical(
                            rs.getInt("id_etablissement"), rs.getString("etab_libelle")));
                    c.setDateConsultation(rs.getDate("date_consultation"));
                    c.setPoids(rs.getDouble("poids"));
                    c.setTensionSystolique(rs.getInt("tension_systolique"));
                    c.setTensionDiastolique(rs.getInt("tension_diatoliaue"));
                    c.setSymptomes(rs.getString("symptomes"));
                    c.setDiagnostic(rs.getString("diagnostic"));
                    c.setBattementCoeur(rs.getDouble("battement_coeur"));
                    c.setTemperatures(rs.getDouble("temperature"));
                    liste.add(c);
                }
            }
        }
        return liste;
    }


    public void findByPatient() throws Exception{
        try{
            getPatient().setConsultations(Consultation.findByPatient(getPatient()));
        }
        catch(Exception e){
            throw e;
        }
    }

    public static List<Consultation> findByMedecin(Medecin med) throws Exception{
        List<Consultation> liste = new ArrayList<>();
                    String sql = "SELECT c.*, p.nom AS pat_nom, p.prenom AS pat_prenom, e.libelle AS etab_libelle "
                    + "FROM t_consultation c "
                    + "JOIN t_medecin m ON m.id = c.id_medecin "
                    + "JOIN t_patient p ON p.id = c.id_patient "
                    + "JOIN etablissement_medical e ON e.id = c.id_etablissement "
                    + "WHERE c.id_medecin = ? ORDER BY c.date_consultation DESC";
        try (Connection conn = UtilDb.getConn();
            PreparedStatement p = conn.prepareStatement(sql)) {
            p.setInt(1, med.getId());
            try (ResultSet rs = p.executeQuery()) {
                while (rs.next()) {
                    Patient pat = new Patient(rs.getInt("id_patient"));
                    pat.setNom(rs.getString("pat_nom"));
                    pat.setPrenom(rs.getString("pat_prenom"));

                    Consultation c = new Consultation();
                    c.setId(rs.getInt("id"));
                    c.setPatient(pat);
                    c.setEtablissement(new EtablissementMedical(
                            rs.getInt("id_etablissement"), rs.getString("etab_libelle")));
                    c.setDateConsultation(rs.getDate("date_consultation"));
                    c.setPoids(rs.getDouble("poids"));
                    c.setTensionSystolique(rs.getInt("tension_systolique"));
                    c.setTensionDiastolique(rs.getInt("tension_diatoliaue"));
                    c.setSymptomes(rs.getString("symptomes"));
                    c.setDiagnostic(rs.getString("diagnostic"));
                    c.setBattementCoeur(rs.getDouble("battement_coeur"));
                    c.setTemperatures(rs.getDouble("temperature"));
                    liste.add(c);
                }
            }
        }
        return liste;
    }
    
    public static List<Consultation> findAllWithFiltre(FiltreConsultation f) throws Exception{
        List<Consultation> liste = new ArrayList<>();
        List<Object> listObject = new ArrayList<>();
        String sql = "SELECT c.*, m.nom AS med_nom, m.prenom AS med_prenom, p.nom AS pat_nom, p.prenom AS pat_prenom, e.libelle AS etab_libelle "
                    + "FROM t_consultation c "
                    + "JOIN t_medecin m ON m.id = c.id_medecin "
                    + "JOIN t_patient p ON p.id = c.id_patient "
                    + "JOIN etablissement_medical e ON e.id = c.id_etablissement "
                    + "WHERE 1=1 ";

        if(f.getPatient() != null && f.getPatient().getId() > 0){
            sql = sql + " AND c.id_patient = ? ";
            listObject.add(f.getPatient().getId());
        }
        if(f.getMedecin() != null && f.getMedecin().getId() > 0){
            sql = sql + " AND c.id_medecin = ? ";
            listObject.add(f.getMedecin().getId());
        }
        if(f.getEtabMed() != null && f.getEtabMed().getId() > 0){
            sql = sql + " AND c.id_etablissement = ? ";
            listObject.add(f.getEtabMed().getId());
        }
        sql = sql + " ORDER BY c.date_consultation DESC";

        try (Connection conn = UtilDb.getConn();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            for(int i=0;i<listObject.size();i++){
                ps.setObject(i + 1, listObject.get(i));
            }
            try (ResultSet rs = ps.executeQuery()) {
                while(rs.next()){
                    Medecin m = new Medecin(rs.getInt("id_medecin"));
                    m.setNom(rs.getString("med_nom"));
                    m.setPrenom(rs.getString("med_prenom"));

                    Patient pat = new Patient(rs.getInt("id_patient"));
                    pat.setNom(rs.getString("pat_nom"));
                    pat.setPrenom(rs.getString("pat_prenom"));

                    Consultation c = new Consultation();
                    c.setId(rs.getInt("id"));
                    c.setMedecin(m);
                    c.setPatient(pat);
                    c.setEtablissement(new EtablissementMedical(
                            rs.getInt("id_etablissement"), rs.getString("etab_libelle")));
                    c.setDateConsultation(rs.getDate("date_consultation"));
                    c.setPoids(rs.getDouble("poids"));
                    c.setTensionSystolique(rs.getInt("tension_systolique"));
                    c.setTensionDiastolique(rs.getInt("tension_diatoliaue"));
                    c.setSymptomes(rs.getString("symptomes"));
                    c.setDiagnostic(rs.getString("diagnostic"));
                    c.setBattementCoeur(rs.getDouble("battement_coeur"));
                    c.setTemperatures(rs.getDouble("temperature"));

                    liste.add(c);
                }
            }
        } catch (Exception e) {
            throw e;
        }
        return liste ; 
    }

    public static List<Consultation> findAll() throws Exception{
        List<Consultation> liste = new ArrayList<>();
        Medecin med = new Medecin();
        Patient pat = new Patient();
        EtablissementMedical etab = new EtablissementMedical();
        FiltreConsultation f = new FiltreConsultation();
        f.setEtabMed(etab);
        f.setMedecin(med);
        f.setPatient(pat);
            try {
                liste = findAllWithFiltre(f);
            } catch (Exception e) {
                throw e;
            }
        return liste;
    }
}
