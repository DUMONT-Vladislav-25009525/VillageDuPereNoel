package village;

import personnages.Nourriture;
import personnages.Personnage;

import java.util.List;

public interface BatimentSimulable {
    String getNom();

    double getSuperficie();

    int getCapaciteAccueil();

    List<Personnage> getPersonnages();

    String afficherCaracteristiques();

    boolean accueillir(Personnage personnage);

    boolean retirer(Personnage personnage);

    boolean entretenir();

    void degraderProprete();

    default boolean estReserve() {
        return false;
    }

    default boolean reapprovisionner(Nourriture nourriture, int quantite) {
        return false;
    }
}
