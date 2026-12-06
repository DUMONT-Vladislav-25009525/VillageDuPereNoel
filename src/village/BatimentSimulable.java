package village;

import personnages.Nourriture;
import personnages.Personnage;
import java.util.List;

// Interface pour manipuler les bâtiments dans Village et PereNoel en attendant le merge de Batiment
public interface BatimentSimulable {
    default String getNom() {
        return getClass().getSimpleName();
    }

    double getSuperficie();
    int getCapaciteAccueil();
    List<Personnage> getPersonnages();

    String afficherCaracteristiques();
    boolean accueillir(Personnage personnage);
    boolean retirer(Personnage personnage);
    boolean entretenir();
    void degraderProprete();

    default void tourDeSimulation() {
    }

    default boolean estReserve() {
        return false;
    }

    default void reapprovisionner(Nourriture nourriture, int quantite) {
    }
}
