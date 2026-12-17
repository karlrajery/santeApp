package model;

import java.sql.Connection;
import java.sql.PreparedStatement;

import util.UtilDb;

import java.util.ArrayList;
import java.util.List;

public class EtablissementMedical {
    private int id;
    private String libelle;

    public int getId() {
        return this.id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getLibelle() {
        return this.libelle;
    }
    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public EtablissementMedical(){

    }

    public EtablissementMedical(int id){
        this.setId(id);
    }

    public EtablissementMedical(String libelle){
        this.setLibelle(libelle);
    }

    public EtablissementMedical(int id,String libelle){
        this.setId(id);
        this.setLibelle(libelle);
    }

    public void save() throws Exception{
        Connection conn = null;
        PreparedStatement p = null;
        String sql = "INSERT INTO etablissement_medical (libelle) VALUES (?)";

        try {
            conn = UtilDb.getConn();
            p = conn.prepareStatement(sql);
            p.setString(1, getLibelle());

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
    }

    public EtablissementMedical findById() throws Exception{
        Connection conn = null;
        PreparedStatement p = null;
        String sql = "SELECT * FROM etablissement_medical WHERE id = ?";

        try {
            conn = UtilDb.getConn();
            p = conn.prepareStatement(sql);
            p.setInt(1, getId());
            var rs = p.executeQuery();

            if(rs.next()){
                this.setLibelle(rs.getString("libelle"));
            }
        } catch (Exception e) {
            throw e;
        }
        finally {
            if (p != null) {
                p.close();
            }
            if (conn != null) {
                conn.close();
            }
        }
        return this;
    }

    public static List<EtablissementMedical> findAll() throws Exception{
        List<EtablissementMedical> liste = new ArrayList<>();
        Connection conn = null;
        PreparedStatement p = null;
        String sql = "SELECT * FROM etablissement_medical";

        try {
            conn = UtilDb.getConn();
            p = conn.prepareStatement(sql);
            var rs = p.executeQuery();

            while(rs.next()){
                liste.add(new EtablissementMedical(rs.getInt("id"), rs.getString("libelle")));
            }
        } catch (Exception e) {
            throw e;
        }
        finally {
            if (p != null) {
                p.close();
            }
            if (conn != null) {
                conn.close();
            }
        }
        return liste;
    }

}
