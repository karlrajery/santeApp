package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import util.UtilDb;

public class Specialite {
    private int id;
    private String libelle;
    private List<Medecin> med;

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getLibelle() {
        return libelle;
    }
    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }
    public List<Medecin> getMed() {
        return med;
    }
    public void setMed(List<Medecin> med) {
        this.med = med;
    }

    public Specialite(){

    }
    public Specialite(int id){
        this.setId(id);
    }
    public Specialite(String libelle,List<Medecin> med){
        this.setLibelle(libelle);
        this.setMed(med);
    }
    public Specialite(String libelle){
        this.setLibelle(libelle);
    }
    public Specialite(int id,String libelle){
        this.setId(id);
        this.setLibelle(libelle);
    }
    public Specialite(int id,String libelle,List<Medecin> med){
        this.setId(id);
        this.setLibelle(libelle);
        this.setMed(med);
    }

    public void save() throws Exception{
        Connection conn = null;
        PreparedStatement p = null;
        String sql = "insert into t_specialite (libelle) "
        + "values (?)";

        try {
            conn = UtilDb.getConn();
            conn.setAutoCommit(false);
            p = conn.prepareStatement(sql);
            p.setString(1,this.getLibelle());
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

    public static void saveMedecinSpecialite(int idMed,int idSpe , Connection conn)throws Exception{
        String sqlSpe = "insert into medecin_specialite (id_medecin,id_specialite) values (?,?)";
        try (PreparedStatement ps = conn.prepareStatement(sqlSpe)) {
            ps.setInt(2,idSpe);
            ps.setInt(1,idMed);
            ps.execute();
        }
    }


    public void add(Medecin m){
        if(this.med == null){
            this.med = new ArrayList<>();
        }
        for(Medecin x : this.med){
            if(x.getId() == m.getId()){
                return;
            }
        }
        this.med.add(m);
    }

    public static List<Specialite> findAll() throws Exception{
        List<Specialite> liste = new ArrayList<>();
        try (Connection conn = UtilDb.getConn();
             PreparedStatement ps = conn.prepareStatement("SELECT * from t_specialite");
                ResultSet rs = ps.executeQuery()) {
            while(rs.next()){
                liste.add(new Specialite(rs.getInt("id"),rs.getString("libelle")));
            }
        } catch (Exception e) {
            System.out.println("Erreur findAll : " + e.getMessage());
            throw e;
        }
        return liste;
    }

    public Specialite findById() throws Exception{
        try (Connection conn = UtilDb.getConn();
             PreparedStatement ps = conn.prepareStatement("SELECT * from t_specialite where id = ?")) {
            ps.setInt(1,this.getId());
            try (ResultSet rs = ps.executeQuery()) {
                if(rs.next()){
                    return new Specialite(rs.getInt("id"),rs.getString("libelle"));
                }
                return null;
            }
        } catch (Exception e) {
            System.out.println("Erreur findById : " + e.getMessage());
            throw e;
        }
    }

    public void afficher(){
        System.out.println("\n");
        System.out.println("Specialite " + getId());
        System.out.println("Libelle " + getLibelle());
        System.out.println("\n");
    }

        @Override
public String toString() {
    return libelle;
}
}
