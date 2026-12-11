package champollion;

import java.util.Date;

public class Intervention {
    private final UE matiere;
    private final TypeIntervention type;
    private final Salle lieu;
    private final Date debut;
    private final int heureDebut;
    private final int duree;
    private boolean annulee = false;

    public Intervention(UE matiere, TypeIntervention type, Salle lieu,
                        Date debut, int heureDebut, int duree) {
        if (matiere == null) {
            throw new IllegalArgumentException("La matière ne peut pas être null");
        }
        if (type == null) {
            throw new IllegalArgumentException("Le type d'intervention ne peut pas être null");
        }
        if (lieu == null) {
            throw new IllegalArgumentException("La salle ne peut pas être null");
        }
        if (debut == null) {
            throw new IllegalArgumentException("La date de début ne peut pas être null");
        }
        if (duree < 0) {
            throw new IllegalArgumentException("La durée ne peut pas être négative");
        }

        this.matiere = matiere;
        this.type = type;
        this.lieu = lieu;
        this.debut = debut;
        this.heureDebut = heureDebut;
        this.duree = duree;
    }

    public UE getMatiere() { return matiere; }
    public TypeIntervention getType() { return type; }
    public Salle getLieu() { return lieu; }
    public Date getDebut() { return debut; }
    public int getHeureDebut() { return heureDebut; }
    public int getDuree() { return duree; }
    public boolean isAnnulee() { return annulee; }
    public void setAnnulee(boolean annulee) { this.annulee = annulee; }
}