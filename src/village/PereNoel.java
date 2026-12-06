package village;

import personnages.Personnage;

// Singleton : il n'y a qu'un seul Père Noël et il n'a pas de caractéristiques
public class PereNoel {
    private static final PereNoel instance = new PereNoel();

    private PereNoel() {
    }

    public static PereNoel getInstance() {
        return instance;
    }

    public String examinerBatiment(BatimentSimulable batiment) {
        if (batiment == null) {
            throw new IllegalArgumentException("Le bâtiment ne peut pas être null");
        }
        return batiment.afficherCaracteristiques();
    }

    public boolean demanderEntretien(BatimentSimulable batiment) {
        if (batiment == null) {
            throw new IllegalArgumentException("Le bâtiment ne peut pas être null");
        }
        return batiment.entretenir();
    }

    public boolean transfererPersonnage(Personnage p, BatimentSimulable origine, BatimentSimulable destination) {
        if (p == null || origine == null || destination == null) {
            throw new IllegalArgumentException("Paramètres invalides pour le transfert");
        }
        if (origine == destination) {
            return false;
        }
        if (!origine.retirer(p)) {
            return false;
        }
        if (!destination.accueillir(p)) {
            // Si la destination refuse, on remet le personnage là où il était
            origine.accueillir(p);
            return false;
        }
        return true;
    }
}
