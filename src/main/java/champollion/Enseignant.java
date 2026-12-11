package champollion;

import java.util.ArrayList;
import java.util.List;

/**
 * Un enseignant est caractérisé par les informations suivantes : son nom, son adresse email, et son service prévu,
 * et son emploi du temps.
 */
public class Enseignant extends Personne {

    private final List<ServicePrevu> servicesPrevus = new ArrayList<>();

    public Enseignant(String nom, String email) {
        super(nom, email);
    }

    /**
     * Calcule le nombre total d'heures prévues pour cet enseignant en "heures équivalent TD".
     */
    public int heuresPrevues() {
        double total = 0.0;
        for (ServicePrevu service : servicesPrevus) {
            total += service.heuresEquivalentTD();
        }
        return (int) Math.round(total);
    }

    /**
     * Calcule le nombre total d'heures prévues pour cet enseignant dans l'UE spécifiée.
     */
    public int heuresPrevuesPourUE(UE ue) {
        double total = 0.0;
        for (ServicePrevu service : servicesPrevus) {
            if (service.getUE().equals(ue)) {
                total += service.heuresEquivalentTD();
            }
        }
        return (int) Math.round(total);
    }

    /**
     * Ajoute un enseignement au service prévu pour cet enseignant.
     */
    public void ajouteEnseignement(UE ue, int volumeCM, int volumeTD, int volumeTP) {
        if (ue == null) {
            throw new IllegalArgumentException("L'UE ne peut pas être null");
        }
        if (volumeCM < 0 || volumeTD < 0 || volumeTP < 0) {
            throw new IllegalArgumentException("Les volumes d'enseignement ne peuvent pas être négatifs");
        }
        servicesPrevus.add(new ServicePrevu(ue, volumeCM, volumeTD, volumeTP));
    }

}
