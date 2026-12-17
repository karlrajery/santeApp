package model;

import java.util.List;

public class FiltreMedecin{
    private String nom;
    private List<Integer> specialites;


    public String getNom() {
        return nom;
    }
    public void setNom(String nom) {
        this.nom = nom;
    }
    public List<Integer> getSpecialites() {
        return specialites;
    }
    public void setSpecialites(List<Integer> specialites) {
        this.specialites = specialites;
    }

    public FiltreMedecin(){

    }

    public FiltreMedecin(String nom,List<Integer> spe){
        this.setNom(nom);
        this.setSpecialites(spe);
    }
    

}