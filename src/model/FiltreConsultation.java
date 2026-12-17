package model;

public class FiltreConsultation {
    private Patient patient;
    private Medecin medecin;
    private EtablissementMedical etabMed;

    public FiltreConsultation() {
    }



    public FiltreConsultation(Patient patient, Medecin medecin, EtablissementMedical etabMed) {
        this.patient = patient;
        this.medecin = medecin;
        this.etabMed = etabMed;
    }
    
    

    public EtablissementMedical getEtabMed() {
        return this.etabMed;
    }
    public void setEtabMed(EtablissementMedical etabMed) {
        this.etabMed = etabMed;
    }
    public Patient getPatient() {
        return this.patient;
    }
    public void setPatient(Patient patient) {
        this.patient = patient;
    }
    public Medecin getMedecin() {
        return this.medecin;
    }
    public void setMedecin(Medecin medecin) {
        this.medecin = medecin;
    }
}
