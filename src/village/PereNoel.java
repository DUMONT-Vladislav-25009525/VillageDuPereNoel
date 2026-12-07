package village;

import Batiments.Batiment;
import personnages.Personnage;

// Singleton : il n'y a qu'un seul Père Noël et il n'a pas de caractéristiques
public class PereNoel {
    private static final PereNoel instance = new PereNoel();

    private PereNoel() {
    }

    public static PereNoel getInstance() {
        return instance;
    }

    public void examinerBatiment(Batiment batiment) {
        if (batiment == null) {
            throw new IllegalArgumentException("Le bâtiment ne peut pas être null");
        }
        batiment.afficher();
    }

    public boolean demanderEntretien(Batiment batiment) {
        if (batiment == null) {
            throw new IllegalArgumentException("Le bâtiment ne peut pas être null");
        }
        return batiment.entretenir();
    }

    public boolean transfererPersonnage(Personnage p, Batiment origine, Batiment destination) {
        if (p == null || origine == null || destination == null) {
            throw new IllegalArgumentException("Paramètres invalides pour le transfert");
        }
        if (origine == destination) {
            return false;
        }
        return origine.transferer(p, destination);
    }
}
