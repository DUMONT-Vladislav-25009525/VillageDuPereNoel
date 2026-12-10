package personnages;

import batiments.types.Confiserie;
import batiments.types.Enclos;
import org.junit.jupiter.api.Test;
import personnages.creatures.lycanthropes.Lycanthrope;
import personnages.creatures.Renne;
import personnages.humanoides.Lutin;

import static org.junit.jupiter.api.Assertions.*;

class CreatureDevorerTest {

    @Test
    void devorerReussitALExterieurEtTueLaVictime() {
        Lycanthrope lycan = new Lycanthrope("Fenrir", Sexe.HOMME, 50, 10, 10, 20, false);
        Lutin victime = new Lutin("Victime", Sexe.FEMME, 25, 0, 0, 30, false);
        victime.etreBruyant();

        lycan.devorer(victime);

        assertFalse(victime.isEnVie());
        assertEquals(Bruyance.CALME, victime.getBruyance());
        assertTrue(lycan.isEnVie());
    }

    @Test
    void devorerReussitDansUnMemeBatimentEtEvinceLaVictime() {
        Confiserie confiserie = new Confiserie();
        confiserie.ouvrir();

        Lycanthrope lycan = new Lycanthrope("Fenrir", Sexe.HOMME, 50, 0, 0, 20, false);
        Lutin victime = new Lutin("Victime", Sexe.AUTRE, 25, 0, 0, 30, false);
        lycan.seDeplacer(confiserie);
        victime.seDeplacer(confiserie);

        lycan.devorer(victime);

        assertFalse(victime.isEnVie());
        assertNull(victime.getLocalisation());
        assertFalse(confiserie.getPersonnages().contains(victime));
        assertTrue(confiserie.getPersonnages().contains(lycan));
        assertTrue(lycan.isEnVie());
    }

    @Test
    void devorerPeutMangerUnHumanoideEnReposAuMemeEndroit() {
        Renne renne = new Renne("Rudolph", Sexe.HOMME, 8, 0, 0, 10, false);
        Lutin dormeur = new Lutin("Dormeur", Sexe.HOMME, 20, 0, 0, 10, true);

        renne.devorer(dormeur);

        assertFalse(dormeur.isEnVie());
    }

    @Test
    void devorerLeveExceptionSiCreatureEnReposOuDecedee() {
        Lycanthrope lycan = new Lycanthrope("Fenrir", Sexe.HOMME, 50, 0, 0, 20, true);
        Lutin victime = new Lutin("Victime", Sexe.FEMME, 25, 0, 0, 30, false);

        assertThrows(IllegalStateException.class, () -> lycan.devorer(victime));
        assertTrue(victime.isEnVie());

        lycan.seMettreEnActivite();
        lycan.mourir();
        assertThrows(IllegalStateException.class, () -> lycan.devorer(victime));
        assertTrue(victime.isEnVie());
    }

    @Test
    void devorerLeveExceptionSiHumanoideNullOuDejaDecede() {
        Lycanthrope lycan = new Lycanthrope("Fenrir", Sexe.HOMME, 50, 0, 0, 20, false);
        Lutin dejaMort = new Lutin("Mort", Sexe.AUTRE, 20, 0, 0, 10, false);
        dejaMort.mourir();

        assertThrows(IllegalArgumentException.class, () -> lycan.devorer(null));
        assertThrows(IllegalStateException.class, () -> lycan.devorer(dejaMort));
    }

    @Test
    void devorerLeveExceptionSiLesPersonnagesNeSontPasAuMemeEndroit() {
        Confiserie confiserie = new Confiserie();
        Enclos enclos = new Enclos(true);
        confiserie.ouvrir();

        Lycanthrope lycanExterieur = new Lycanthrope("Exterieur", Sexe.HOMME, 50, 0, 0, 20, false);
        Lycanthrope lycanEnclos = new Lycanthrope("Enclos", Sexe.HOMME, 50, 0, 0, 20, false);
        Lutin lutinConfiserie = new Lutin("Confiserie", Sexe.FEMME, 25, 0, 0, 30, false);
        Lutin lutinExterieur = new Lutin("Dehors", Sexe.FEMME, 25, 0, 0, 30, false);

        lycanEnclos.seDeplacer(enclos);
        lutinConfiserie.seDeplacer(confiserie);

        assertThrows(IllegalStateException.class, () -> lycanExterieur.devorer(lutinConfiserie));
        assertThrows(IllegalStateException.class, () -> lycanEnclos.devorer(lutinExterieur));
        assertThrows(IllegalStateException.class, () -> lycanEnclos.devorer(lutinConfiserie));

        assertTrue(lutinConfiserie.isEnVie());
        assertTrue(lutinExterieur.isEnVie());
    }
}
