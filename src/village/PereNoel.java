package village;

import personnages.Personnage;

/**
 * Représente l'unique Père Noël du village (pattern Singleton).
 * Conformément au cahier des charges, il ne possède aucune caractéristique métier.
 */
public final class PereNoel {
    private static PereNoel instance;

    private PereNoel() {
    }

    public static PereNoel getInstance() {
        if (instance == null) {
            instance = new PereNoel();
        }
        return instance;
    }

    /**
     * Examine un bâtiment en retournant ses caractéristiques et ses occupants.
     */
    public String examinerBatiment(BatimentSimulable batiment) {
        if (batiment == null) {
            throw new IllegalArgumentException("Le bâtiment à examiner ne peut pas être null.");
        }
        return batiment.afficherCaracteristiques();
    }

    /**
     * Demande l'entretien d'un bâtiment (réussit uniquement s'il est sale et vide).
     */
    public boolean demanderEntretien(BatimentSimulable batiment) {
        if (batiment == null) {
            throw new IllegalArgumentException("Le bâtiment à entretenir ne peut pas être null.");
        }
        return batiment.entretenir();
    }

    /**
     * Transfère un personnage d'un bâtiment d'origine vers un bâtiment de destination.
     * En cas de refus de la destination, le personnage est replacé dans le bâtiment d'origine.
     */
    public boolean transfererPersonnage(
            Personnage personnage,
            BatimentSimulable origine,
            BatimentSimulable destination
    ) {
        if (personnage == null || origine == null || destination == null) {
            throw new IllegalArgumentException("Le personnage et les bâtiments ne peuvent pas être null.");
        }
        if (origine == destination) {
            return false;
        }
        if (!origine.retirer(personnage)) {
            return false;
        }
        if (!destination.accueillir(personnage)) {
            origine.accueillir(personnage);
            return false;
        }
        return true;
    }
}
