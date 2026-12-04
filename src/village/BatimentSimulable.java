package village;

import personnages.Nourriture;
import personnages.Personnage;

import java.util.List;

/**
 * Contrat minimal attendu par {@link Village} et {@link PereNoel} pour interagir
 * avec un bâtiment sans dépendre encore de l'implémentation concrète du package {@code batiments}.
 */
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

    default void reapprovisionner(Nourriture nourriture, int quantite) {
        // Par défaut, seuls les bâtiments de type réserve stockent de la nourriture.
    }
}
