package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;

import util.UtilDb;

public class Patient {
    private int id ;
    private String nom ;
    private String prenom ;
    private Date dateNaissance ;
    private String lieuNaissance ;
    private String genre ;
    private Long contact ; 
    private Long cin ;
    private String adresse ;
    private List<Consultation> consultations ;


    public Patient(){}

    public Patient(int id){
        this.setId(id);
    }

    public Patient(String nom,String prenom, Date day, String lieu,String g,Long contact,Long cin,String adresse){
        this.setNom(nom);
        this.setPrenom(prenom);
        this.setDatenaissance(day);
        this.setLieuNaissance(lieu);
        this.setContact(contact);
        this.setGenre(g);
        this.setCin(cin);
        this.setAdresse(adresse);
    }

    public Patient(int id,String nom,String prenom, Date day, String lieu,String g,Long contact,Long cin,String adresse){
        this.setId(id);
        this.setNom(nom);
        this.setPrenom(prenom);
        this.setDatenaissance(day);
        this.setLieuNaissance(lieu);
        this.setContact(contact);
        this.setGenre(g);
        this.setCin(cin);
        this.setAdresse(adresse);
    }

    public int getId() {
        return this.id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getNom() {
        return this.nom;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }
    public String getPrenom() {
        return this.prenom;
    }
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }
    public Date getDatenaissance() {
        return this.dateNaissance;
    }
    public void setDatenaissance(Date datenaissance) {
        this.dateNaissance = datenaissance;
    }
    public String getLieuNaissance() {
        return lieuNaissance;
    }
    public void setLieuNaissance(String lieuNaissance) {
        this.lieuNaissance = lieuNaissance;
    }
    public String getGenre() {
        return this.genre;
    }
    public void setGenre(String genre) {
        this.genre = genre;
    }
    public Long getContact() {
        return this.contact;
    }
    public void setContact(Long contact) {
        this.contact = contact;
    }
    public Long getCin() {
        return this.cin;
    }
    public void setCin(Long cin) {
        this.cin = cin;
    }
    public String getAdresse() {
        return this.adresse;
    }
    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }
    public List<Consultation> getConsultations(){
        return this.consultations;
    }
    public void setConsultations(List<Consultation> consu){
        this.consultations = consu;
    }

    public void save() throws Exception{
        Connection   conn = null;
        PreparedStatement p = null;
        String sql = "insert into t_patient (nom,prenom,naissance_date,lieu_naissance,genre,contact,cin,adresse) "
        + "values (?, ?, ?, ?, ?, ?, ?, ?)";

        try {
            conn = UtilDb.getConn();
            conn.setAutoCommit(false);
            p = conn.prepareStatement(sql);
            p.setString(1, this.getNom());
            p.setString(2, this.getPrenom());
            p.setDate(3, new java.sql.Date(this.getDatenaissance().getTime()));
            p.setString(4, this.getLieuNaissance());
            p.setString(5,this.getGenre());
            if (this.getContact() == null) {
                p.setNull(6, java.sql.Types.BIGINT);
            } else {
                p.setLong(6, this.getContact());
            }
            if (this.getCin() == null) {
                p.setNull(7, java.sql.Types.BIGINT);
            } else {
                p.setLong(7, this.getCin());
            }
            p.setString(8,this.getAdresse());
            p.executeUpdate();
            conn.commit();
        } catch (Exception e) {
            try {
                if(conn != null){
                    conn.rollback();
                }
            } catch (Exception ex) {
                System.out.println("Erreur rollback : " + ex.getMessage());
                throw ex;
            }
            System.out.println("Erreur save : " + e.getMessage());
            throw e;
        } finally {
            try {
                if(p != null){
                    p.close();
                }
                if(conn != null){
                    conn.close();
                }
            } catch (Exception e) {
                System.out.println("Erreur fermeture : " + e.getMessage());
                throw e;
            }
        }
    }

    public static List<Patient> findAll() throws Exception{
        List<Patient> liste = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        String sql = "SELECT * from t_patient";

        try {
            conn = UtilDb.getConn();
            ps = conn.prepareStatement(sql);
            try(ResultSet rs = ps.executeQuery()){
                while (rs.next()) {
                    Long contact = rs.getLong("contact");
                    if (rs.wasNull()) {
                        contact = null;
                    }
                    Long cin = rs.getLong("cin");
                    if (rs.wasNull()) {
                        cin = null;
                    }
                    liste.add(new Patient(rs.getInt("id"),rs.getString("nom"),rs.getString("prenom"),rs.getDate("naissance_date"),
                    rs.getString("lieu_naissance"),rs.getString("genre"),contact,cin,rs.getString("adresse")));
                }
            }
        } catch (Exception e) {
            System.out.println("Erreur findAll : " + e.getMessage());
            throw e;
        } finally {
            try {
                if(ps != null){
                    ps.close();
                }
                if(conn != null){
                    conn.close();
                }
            } catch (Exception e) {
                System.out.println("Erreur fermeture : " + e.getMessage());
                throw e;
            }
        }
        return liste;
    }

    public void remove() throws Exception{
        Connection conn = null;
        PreparedStatement p = null;
        String sql = "delete from t_patient where id = ?";

        try {
            conn = UtilDb.getConn();
            conn.setAutoCommit(false);
            p = conn.prepareStatement(sql);
            p.setInt(1, getId());
            p.executeUpdate();
            conn.commit();
        } catch (Exception e) {
            try {
                if(conn != null){
                    conn.rollback();
                }
            } catch (Exception ex) {
                System.out.println("Erreur rollback : " + ex.getMessage());
                throw ex;
            }
            System.out.println("Erreur remove : " + e.getMessage());
            throw e;
        } finally {
            try {
                if(p != null){
                    p.close();
                }
                if(conn != null){
                    conn.close();
                }
            } catch (Exception e) {
                System.out.println("Erreur fermeture : " + e.getMessage());
                throw e;
            }
        }
    }

        public Patient findById() throws Exception{
        Patient p = new Patient();
        Connection conn = null;
        PreparedStatement ps = null;
        String sql = "SELECT * from t_patient where id = ?";

        try {
            conn = UtilDb.getConn();
            ps = conn.prepareStatement(sql);
            ps.setInt(1, getId());
            try(ResultSet rs = ps.executeQuery()){
                while (rs.next()) {
                    Long contact = rs.getLong("contact");
                    if (rs.wasNull()) {
                        contact = null;
                    }
                    Long cin = rs.getLong("cin");
                    if (rs.wasNull()) {
                        cin = null;
                    }
                    p = new Patient(rs.getInt("id"),rs.getString("nom"),rs.getString("prenom"),rs.getDate("naissance_date"),
                        rs.getString("lieu_naissance"),rs.getString("genre"),contact,cin,rs.getString("adresse"));
                }
            }
        } catch (Exception e) {
            System.out.println("Erreur findById : " + e.getMessage());
            throw e;
        } finally {
            try {
                if(ps != null){
                    ps.close();
                }
                if(conn != null){
                    conn.close();
                }
            } catch (Exception e) {
                System.out.println("Erreur fermeture : " + e.getMessage());
                throw e;
            }
        }
        return p;
    }


    public void afficher(){ 
        System.out.println("____________________________________");
        System.out.println("|Id                 | " + this.getId());
        System.out.println("|Nom                | " + this.getNom());
        System.out.println("|Prenom             | " + this.getPrenom());
        System.out.println("|Date de Naissance  | " + this.getDatenaissance());
        System.out.println("|Lieu de naissance  | " + this.getLieuNaissance());
        System.out.println("|Genre              | " + this.getGenre());
        System.out.println("|Contact            | " + this.getContact());
        System.out.println("|Cin                | " + this.getCin());
        System.out.println("|Adresse            | " + this.getAdresse());
        System.out.println("____________________________________");

    }

}
