package testMain;


import model.*;

import java.util.ArrayList;
import java.util.List;

public class Main {
    // public static void main(String[] args) {
    //     Specialite spe1 = new Specialite("Dermatologue");
    //     Specialite spe2 = new Specialite("Chirugie generele");
    //     Specialite spe3 = new Specialite("Ophtalmologue");
    //     // Specialite spe4 = new Specialite("Cardiologue");
    //     // Specialite spe5 = new Specialite("Cancerologie");
    //     // Specialite spe6 = new Specialite("Urologie");
    //     // Specialite spe7 = new Specialite("Rhumatologie");
    //     // Specialite spe8 = new Specialite("Virologie");
    //     List<Specialite> spe = new ArrayList<>();
    //     spe.add(spe1);
    //     spe.add(spe2);
    //     spe.add(spe3);
    //     Medecin med = new Medecin("Amboara", "Manuel", "F", new Date(108,12,12), "Betongolo",spe);
    //     try {
    //         // spe1.save();
    //         // spe2.save();
    //         // spe3.save();
    //         // spe4.save();
    //         // spe5.save();
    //         // spe6.save();
    //         // spe7.save();
    //         // spe8.save();
    //         med.save();
    //         // List<Specialite> spe = Specialite.findAll();
    //         // for(int i=0;i<spe.size();i++){
    //         //     spe.get(i).afficher();
    //         // }
    //     } catch (Exception e) {
    //         e.printStackTrace();
    //     }
    // }

    public static void main(String[] args) {
    try {
        // 1. À faire UNE SEule fois (sinon doublons), puis commenter
        // new Specialite("Cancerologue").save();
        // new Specialite("Chirurgie plastique").save();
        // new Specialite("Virologue").save();

        // 2. Récupérer les spécialités de la base (avec leurs vrais id)
        List<Specialite> toutes = Specialite.findAll();

        // 3. Créer le médecin et lui ajouter des spécialités existantes
        Medecin med = new Medecin("Peter", "Netanyahou", "M",
                java.sql.Date.valueOf("1985-03-10"), "Fiadanamange", new ArrayList<>());
        med.add(toutes.get(1));
        med.add(toutes.get(3));
        med.save();
        med.afficher();

        // 4. Vérifier
        // Medecin m = new Medecin(med.getId()).findById();
        // for (Specialite s : m.getSpe()) {
        //     s.afficher();
        // }
    } catch (Exception e) {
        e.printStackTrace();
    }
}
}
