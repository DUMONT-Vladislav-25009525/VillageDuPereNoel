package characters;

import buildings.types.CandyShop;
import buildings.types.Enclosure;
import org.junit.jupiter.api.Test;
import characters.creatures.werewolves.Werewolf;
import characters.creatures.Reindeer;
import characters.humanoids.Elf;

import static org.junit.jupiter.api.Assertions.*;

class CreatureDevourTest {

    @Test
    void devorerReussitALExterieurEtTueLaVictime() {
        Werewolf lycan = new Werewolf("Fenrir", Gender.MALE, 50, 10, 10, 20, false);
        Elf victime = new Elf("Victime", Gender.FEMALE, 25, 0, 0, 30, false);
        victime.beNoisy();

        lycan.devour(victime);

        assertFalse(victime.isAlive());
        assertEquals(NoiseLevel.QUIET, victime.getNoiseLevel());
        assertTrue(lycan.isAlive());
    }

    @Test
    void devorerReussitDansUnMemeBatimentEtEvinceLaVictime() {
        CandyShop confiserie = new CandyShop();
        confiserie.open();

        Werewolf lycan = new Werewolf("Fenrir", Gender.MALE, 50, 0, 0, 20, false);
        Elf victime = new Elf("Victime", Gender.OTHER, 25, 0, 0, 30, false);
        lycan.moveTo(confiserie);
        victime.moveTo(confiserie);

        lycan.devour(victime);

        assertFalse(victime.isAlive());
        assertNull(victime.getLocation());
        assertFalse(confiserie.getCharacters().contains(victime));
        assertTrue(confiserie.getCharacters().contains(lycan));
        assertTrue(lycan.isAlive());
    }

    @Test
    void devorerPeutMangerUnHumanoideEnReposAuMemeEndroit() {
        Reindeer renne = new Reindeer("Rudolph", Gender.MALE, 8, 0, 0, 10, false);
        Elf dormeur = new Elf("Dormeur", Gender.MALE, 20, 0, 0, 10, true);

        renne.devour(dormeur);

        assertFalse(dormeur.isAlive());
    }

    @Test
    void devorerLeveExceptionSiCreatureEnReposOuDecedee() {
        Werewolf lycan = new Werewolf("Fenrir", Gender.MALE, 50, 0, 0, 20, true);
        Elf victime = new Elf("Victime", Gender.FEMALE, 25, 0, 0, 30, false);

        assertThrows(IllegalStateException.class, () -> lycan.devour(victime));
        assertTrue(victime.isAlive());

        lycan.startActivity();
        lycan.die();
        assertThrows(IllegalStateException.class, () -> lycan.devour(victime));
        assertTrue(victime.isAlive());
    }

    @Test
    void devorerLeveExceptionSiHumanoideNullOuDejaDecede() {
        Werewolf lycan = new Werewolf("Fenrir", Gender.MALE, 50, 0, 0, 20, false);
        Elf dejaMort = new Elf("Mort", Gender.OTHER, 20, 0, 0, 10, false);
        dejaMort.die();

        assertThrows(IllegalArgumentException.class, () -> lycan.devour(null));
        assertThrows(IllegalStateException.class, () -> lycan.devour(dejaMort));
    }

    @Test
    void devorerLeveExceptionSiLesPersonnagesNeSontPasAuMemeEndroit() {
        CandyShop confiserie = new CandyShop();
        Enclosure enclos = new Enclosure(true);
        confiserie.open();

        Werewolf lycanExterieur = new Werewolf("Exterieur", Gender.MALE, 50, 0, 0, 20, false);
        Werewolf lycanEnclos = new Werewolf("Enclos", Gender.MALE, 50, 0, 0, 20, false);
        Elf lutinConfiserie = new Elf("Confiserie", Gender.FEMALE, 25, 0, 0, 30, false);
        Elf lutinExterieur = new Elf("Dehors", Gender.FEMALE, 25, 0, 0, 30, false);

        lycanEnclos.moveTo(enclos);
        lutinConfiserie.moveTo(confiserie);

        assertThrows(IllegalStateException.class, () -> lycanExterieur.devour(lutinConfiserie));
        assertThrows(IllegalStateException.class, () -> lycanEnclos.devour(lutinExterieur));
        assertThrows(IllegalStateException.class, () -> lycanEnclos.devour(lutinConfiserie));

        assertTrue(lutinConfiserie.isAlive());
        assertTrue(lutinExterieur.isAlive());
    }
}
