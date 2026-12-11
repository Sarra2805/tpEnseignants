package champollion;

public class ServicePrevu {
    private int volumeCM;
    private int volumeTD;
    private int volumeTP;

    public ServicePrevu(int volumeCM, int volumeTD, int volumeTP) {
        verifierVolume(volumeCM, "CM");
        verifierVolume(volumeTD, "TD");
        verifierVolume(volumeTP, "TP");
        this.volumeCM = volumeCM;
        this.volumeTD = volumeTD;
        this.volumeTP = volumeTP;
    }

    public void ajoute(int cm, int td, int tp) {
        verifierVolume(cm, "CM");
        verifierVolume(td, "TD");
        verifierVolume(tp, "TP");
        volumeCM += cm;
        volumeTD += td;
        volumeTP += tp;
    }

    public int getVolume(TypeIntervention type) {
        if (type == null) {
            return 0;
        }
        switch (type) {
            case CM:
                return volumeCM;
            case TD:
                return volumeTD;
            case TP:
                return volumeTP;
            default:
                return 0;
        }
    }

    public double heuresEquivalentTD() {
        return volumeCM * 1.5 + volumeTD + volumeTP * 0.75;
    }

    private static void verifierVolume(int volume, String type) {
        if (volume < 0) {
            throw new IllegalArgumentException("Le volume " + type + " ne peut pas être négatif");
        }
    }
}
