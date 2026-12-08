package batiments;

import batiments.types.Chalet;
import batiments.types.Confiserie;
import org.junit.jupiter.api.Test;
import personnages.humanoides.EnfantVisiteur;
import personnages.humanoides.Lutin;
import personnages.Sexe;

import static org.junit.jupiter.api.Assertions.*;

class ActiviteTest {

    @Test
    void lesActivitesProfessionnellesEtFantastiquesSortentDuReposEtAugmententLaMagie() {
        Lutin lutin = new Lutin("L", Sexe.AUTRE, 10, 0, 0, 0, false, null);

        lutin.seReposer();
        Activite.TRAVAILLER.executer(lutin);
        assertFalse(lutin.isEnRepos());
        assertEquals(8, lutin.getIndicateurMagie());

        lutin.seReposer();
        Activite.SE_DIVERTIR.executer(lutin);
        assertFalse(lutin.isEnRepos());
        assertEquals(9, lutin.getIndicateurMagie());

        lutin.seReposer();
        Activite.COMPORTEMENT_FANTASTIQUE.executer(lutin);
        assertFalse(lutin.isEnRepos());
        assertEquals(20, lutin.getIndicateurMagie());
    }

    @Test
    void unEnfantSeDivertitDansUneConfiserieEtPendantChaqueTour() {
        Confiserie confiserie = new Confiserie();
        confiserie.ouvrir();
        EnfantVisiteur enfant = new EnfantVisiteur("E", Sexe.AUTRE, 8, 25, 0, 0, false, null);

        assertTrue(confiserie.accueillir(enfant));
        assertEquals(40, enfant.getIndicateurMagie());
        assertEquals(20, enfant.getIndicateurFaim());

        confiserie.tourDeSimulation();
        assertEquals(80, enfant.getIndicateurMagie());
    }

    @Test
    void unEnfantSeDivertitPuisSeReposeDansUnChalet() {
        Chalet chalet = new Chalet();
        chalet.ouvrir();
        EnfantVisiteur enfant = new EnfantVisiteur("E", Sexe.AUTRE, 8, 0, 0, 0, false, null);

        assertTrue(chalet.accueillir(enfant));

        assertEquals(36, enfant.getIndicateurMagie());
        assertTrue(enfant.isEnRepos());
    }
}
