package batiments;

import org.junit.jupiter.api.Test;
import personnages.EnfantVisiteur;
import personnages.Lutin;
import personnages.Sexe;

import static org.junit.jupiter.api.Assertions.*;

class ActiviteTest {

    @Test
    void lesActivitesProfessionnellesEtFantastiquesSortentDuReposEtAugmententLaMagie() {
        Lutin lutin = new Lutin("L", Sexe.AUTRE, 10, 0, 0, 0, false);

        lutin.seReposer();
        Activite.TRAVAILLER.executer(lutin);
        assertFalse(lutin.isEnRepos());
        assertEquals(1, lutin.getIndicateurMagie());

        lutin.seReposer();
        Activite.SE_DIVERTIR.executer(lutin);
        assertFalse(lutin.isEnRepos());
        assertEquals(2, lutin.getIndicateurMagie());

        lutin.seReposer();
        Activite.COMPORTEMENT_FANTASTIQUE.executer(lutin);
        assertFalse(lutin.isEnRepos());
        assertEquals(3, lutin.getIndicateurMagie());
    }

    @Test
    void unEnfantSeDivertitDansUneConfiserieEtPendantChaqueTour() {
        Confiserie confiserie = new Confiserie();
        confiserie.ouvrir();
        EnfantVisiteur enfant = new EnfantVisiteur("E", Sexe.AUTRE, 8, 25, 0, 0, false);

        assertTrue(confiserie.accueillir(enfant));
        assertEquals(1, enfant.getIndicateurMagie());
        assertEquals(0, enfant.getIndicateurFaim());

        confiserie.tourDeSimulation();
        assertEquals(2, enfant.getIndicateurMagie());
    }

    @Test
    void unEnfantSeDivertitPuisSeReposeDansUnChalet() {
        Chalet chalet = new Chalet();
        chalet.ouvrir();
        EnfantVisiteur enfant = new EnfantVisiteur("E", Sexe.AUTRE, 8, 0, 0, 0, false);

        assertTrue(chalet.accueillir(enfant));

        assertEquals(1, enfant.getIndicateurMagie());
        assertTrue(enfant.isEnRepos());
    }
}
