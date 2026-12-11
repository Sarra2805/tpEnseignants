package champollion;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Un enseignant est caractérisé par les informations suivantes : son nom, son adresse email, son service prévu
 * et son emploi du temps.
 */
public class Enseignant extends Personne {

    private final Map<UE, ServicePrevu> servicesPrevus = new HashMap<>();
    private final List<Intervention> interventions = new ArrayList<>();

    public Enseignant(String nom, String email) {
        super(nom, email);
    }

    /**
     * Calcule le nombre total d'heures prévues en équivalent TD.
     */
    public int heuresPrevues() {
        double total = 0.0;
        for (ServicePrevu service : servicesPrevus.values()) {
            total += service.heuresEquivalentTD();
        }
        return (int) Math.round(total);
    }

    /**
     * Calcule le nombre d'heures prévues pour une UE donnée en équivalent TD.
     */
    public int heuresPrevuesPourUE(UE ue) {
        if (ue == null) {
            return 0;
        }
        ServicePrevu service = servicesPrevus.get(ue);
        if (service == null) {
            return 0;
        }
        return (int) Math.round(service.heuresEquivalentTD());
    }

    /**
     * Ajoute un enseignement au service prévu de cet enseignant.
     */
    public void ajouteEnseignement(UE ue, int volumeCM, int volumeTD, int volumeTP) {
        if (ue == null) {
            throw new IllegalArgumentException("L'UE ne peut pas être null");
        }
        if (volumeCM < 0 || volumeTD < 0 || volumeTP < 0) {
            throw new IllegalArgumentException("Les volumes d'enseignement ne peuvent pas être négatifs");
        }

        ServicePrevu service = servicesPrevus.get(ue);
        if (service == null) {
            servicesPrevus.put(ue, new ServicePrevu(volumeCM, volumeTD, volumeTP));
        } else {
            service.ajoute(volumeCM, volumeTD, volumeTP);
        }
    }

    public boolean enSousService() {
        return heuresPrevues() < 192;
    }

    public void ajouteIntervention(Intervention intervention) {
        if (intervention == null) {
            throw new IllegalArgumentException("L'intervention ne peut pas être null");
        }
        if (resteAPlanifier(intervention.getMatiere(), intervention.getType()) < intervention.getDuree()) {
            throw new IllegalArgumentException(
                    "Cette intervention dépasse le service prévu pour cette UE et ce type");
        }
        interventions.add(intervention);
    }

    public int resteAPlanifier(UE ue, TypeIntervention type) {
        if (ue == null || type == null) {
            return 0;
        }

        ServicePrevu service = servicesPrevus.get(ue);
        int prevu = service == null ? 0 : service.getVolume(type);

        int planifie = 0;
        for (Intervention intervention : interventions) {
            if (!intervention.isAnnulee()
                    && ue.equals(intervention.getMatiere())
                    && type == intervention.getType()) {
                planifie += intervention.getDuree();
            }
        }
        return prevu - planifie;
    }
}
