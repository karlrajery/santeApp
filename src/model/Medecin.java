package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import util.UtilDb;

public class Medecin {
    private int id;
    private String nom;
    private String prenom;
    private String genre;
    private Date dateNaissance;
    private String lieuNaissance;
    private List <Specialite> spe;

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
    public String getGenre() {
        return this.genre;
    }
    public void setGenre(String genre) {
        this.genre = genre;
    }
    public Date getDateNaissance() {
        return this.dateNaissance;
    }
    public void setDateNaissance(Date dateNaissance) {
        this.dateNaissance = dateNaissance;
    }
    public String getLieuNaissance() {
        return this.lieuNaissance;
    }
    public void setLieuNaissance(String lieuNaissance) {
        this.lieuNaissance = lieuNaissance;
    }
    public List<Specialite> getSpe() {
        return this.spe;
    }
    public void setSpe(List<Specialite> spe) {
        this.spe = spe;
    }

    public Medecin(){}
    
    public Medecin(int id){
        this.setId(id);
    }

        
    public Medecin(String nom,String prenom,String genre,Date dateNaissance,String lieu){
        this.setNom(nom);
        this.setPrenom(prenom);
        this.setGenre(genre);
        this.setDateNaissance(dateNaissance);
        this.setLieuNaissance(lieu);
    }

    public Medecin(String nom,String prenom,String genre,Date dateNaissance,String lieu,List <Specialite> spe){
        this.setNom(nom);
        this.setPrenom(prenom);
        this.setGenre(genre);
        this.setDateNaissance(dateNaissance);
        this.setLieuNaissance(lieu);
        this.setSpe(spe);
    }

    public Medecin(int id,String nom,String prenom,String genre,Date dateNaissance,String lieu,List <Specialite> spe){
        this.setId(id);
        this.setNom(nom);
        this.setPrenom(prenom);
        this.setGenre(genre);
        this.setDateNaissance(dateNaissance);
        this.setLieuNaissance(lieu);
        this.setSpe(spe);
    }


    public void add(Specialite s){
        if(this.spe == null){
            this.spe = new ArrayList<>();
        }
        for(Specialite x : this.spe){
            if(x.getId() == s.getId()){
                return;
            }
        }
        this.spe.add(s);
    }

    public void save() throws Exception{
        String sql = "insert into t_medecin (nom,prenom,genre,date_naissance,lieu_naissance) "
        + "values (?,?,?,?,?)";
        String sqlSpe = "insert into medecin_specialite (id_medecin,id_specialite) values (?,?)";
        try (Connection conn = UtilDb.getConn()) {
            conn.setAutoCommit(false);
            try {
                int idMedecin;
                try (PreparedStatement p = conn.prepareStatement(sql,java.sql.Statement.RETURN_GENERATED_KEYS)) {
                    p.setString(1,this.getNom());
                    p.setString(2,this.getPrenom());
                    p.setString(3,this.getGenre());
                    p.setDate(4,new java.sql.Date(this.getDateNaissance().getTime()));
                    p.setString(5,this.getLieuNaissance());
                    p.executeUpdate();
                    try (ResultSet rs = p.getGeneratedKeys()) {
                        if(!rs.next()){
                            throw new Exception("Id du medecin non genere");
                        }
                        idMedecin = rs.getInt(1);
                    }
                }
                this.setId(idMedecin);
                if(this.getSpe() != null){
                    try (PreparedStatement ps = conn.prepareStatement(sqlSpe)) {
                        for(Specialite s : this.getSpe()){
                            ps.setInt(1,idMedecin);
                            ps.setInt(2,s.getId());
                            ps.addBatch();
                        }
                        ps.executeBatch();
                    }
                }
                conn.commit();
            } catch (Exception e) {
                conn.rollback();
                System.out.println("Erreur save : " + e.getMessage());
                throw e;
            }
        }
    }

    public static List<Medecin> findAll() throws Exception{
        List<Medecin> liste = new ArrayList<>();
        String sqlSpe = "SELECT s.id, s.libelle FROM t_specialite s "
        + "JOIN medecin_specialite ms ON ms.id_specialite = s.id WHERE ms.id_medecin = ?";
        try (Connection conn = UtilDb.getConn();
             PreparedStatement ps = conn.prepareStatement("SELECT * from t_medecin");
                ResultSet rs = ps.executeQuery()) {
            while(rs.next()){
                liste.add(new Medecin(rs.getInt("id"),rs.getString("nom"),rs.getString("prenom"),
                    rs.getString("genre"),rs.getDate("date_naissance"),rs.getString("lieu_naissance"),null));
                try (PreparedStatement psSpe = conn.prepareStatement(sqlSpe)) {
                    for(Medecin m : liste){
                        List<Specialite> spe = new ArrayList<>();
                        psSpe.setInt(1,m.getId());
                        try (ResultSet rsSpe = psSpe.executeQuery()) {
                            while(rsSpe.next()){
                                spe.add(new Specialite(rsSpe.getInt("id"),rsSpe.getString("libelle")));
                            }
                        }
                        m.setSpe(spe);
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Erreur findAll : " + e.getMessage());
            throw e;
        }
        return liste;
    }


    public static List<Medecin> findWithFilter(FiltreMedecin f) throws Exception {
        List<Medecin> liste = new ArrayList<>();
        String sql = "SELECT m.* FROM t_medecin m WHERE 1=1 ";
        List<Object> params = new ArrayList<>();

        if (f.getNom() != null && !f.getNom().isEmpty()) {
            sql = sql + "AND m.nom LIKE ? ";
            params.add("%" + f.getNom() + "%");
        }
        if (f.getSpecialites() != null && !f.getSpecialites().isEmpty()) {
            sql = sql + "AND m.id IN (SELECT id_medecin FROM medecin_specialite WHERE id_specialite IN (";
            for (int i = 0; i < f.getSpecialites().size(); i++) {
                if(i == 0){
                    sql = sql + "?";
                } else {
                    sql = sql + ",?";
                }
                params.add(f.getSpecialites().get(i));
            }
            sql = sql + ")) ";
        }

        String sqlSpe = "SELECT s.id, s.libelle FROM t_specialite s "
            + "JOIN medecin_specialite ms ON ms.id_specialite = s.id WHERE ms.id_medecin = ?";

        try (Connection conn = UtilDb.getConn();
                PreparedStatement ps = conn.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    liste.add(new Medecin(rs.getInt("id"), rs.getString("nom"), rs.getString("prenom"),
                        rs.getString("genre"), rs.getDate("date_naissance"), rs.getString("lieu_naissance"), null));
                    try (PreparedStatement psSpe = conn.prepareStatement(sqlSpe)) {
                        for (Medecin m : liste) {
                            List<Specialite> spe = new ArrayList<>();
                            psSpe.setInt(1, m.getId());
                            try (ResultSet rsSpe = psSpe.executeQuery()) {
                                while (rsSpe.next()) {
                                    spe.add(new Specialite(rsSpe.getInt("id"), rsSpe.getString("libelle")));
                                }
                            }
                            m.setSpe(spe);
                        }
                    }
                }
            }
        }
        return liste;
    }

    public Medecin findById() throws Exception{
        String sqlSpe = "SELECT s.id, s.libelle FROM t_specialite s "
        + "JOIN medecin_specialite ms ON ms.id_specialite = s.id WHERE ms.id_medecin = ?";
        try (Connection conn = UtilDb.getConn();
             PreparedStatement ps = conn.prepareStatement("SELECT * from t_medecin where id = ?")) {
            ps.setInt(1,this.getId());
            try (ResultSet rs = ps.executeQuery()) {
                if(!rs.next()){
                    return null;
                }
                Medecin m = new Medecin(rs.getInt("id"),rs.getString("nom"),rs.getString("prenom"),
                    rs.getString("genre"),rs.getDate("date_naissance"),rs.getString("lieu_naissance"),null);
                List<Specialite> spe = new ArrayList<>();
                try (PreparedStatement psSpe = conn.prepareStatement(sqlSpe)) {
                    psSpe.setInt(1,m.getId());
                    try (ResultSet rsSpe = psSpe.executeQuery()) {
                        while(rsSpe.next()){
                            spe.add(new Specialite(rsSpe.getInt("id"),rsSpe.getString("libelle")));
                        }
                    }
                }
                m.setSpe(spe);
                return m;
            }
        } catch (Exception e) {
            System.out.println("Erreur findById : " + e.getMessage());
            throw e;
        }
    }


    public void afficher(){
    System.out.println("Nom med : " + getNom() + " " + getPrenom());
    if (getSpe() == null || getSpe().isEmpty()) {
        System.out.println("Aucune specialite");
        return;
    }
    for (int i = 0; i < getSpe().size(); i++) {
        System.out.println("Spe med " + (i + 1) + " : " + getSpe().get(i).getLibelle());
    }
    }



}
