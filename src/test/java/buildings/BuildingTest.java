package buildings;

import buildings.rules.AllRule;
import org.junit.jupiter.api.Test;
import characters.humanoids.VisitingChild;
import characters.Npc;
import characters.creatures.Reindeer;
import characters.Gender;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BuildingTest {

    private static Npc personnage(String name) {
        return new VisitingChild(name, Gender.OTHER, 10, 0, 0, 0, false);
    }

    private static final class TestBatiment extends Building {
        private TestBatiment() {
            super(10, 10, List.of(), List.of(new AllRule()));
        }
    }

    @Test
    void accueillirNecessiteBatimentOuvertEtEnregistrePersonnage() {
        TestBatiment batiment = new TestBatiment();
        Npc personnage = personnage("A");

        assertEquals("TestBatiment", batiment.getName());
        assertFalse(batiment.welcome(personnage));
        batiment.open();
        assertTrue(batiment.welcome(personnage));
        assertTrue(batiment.getCharacters().contains(personnage));
        assertEquals(1, batiment.getCharacterCount());
        assertTrue(batiment.displayCharacteristics().contains("TestBatiment"));
        assertTrue(batiment.removeCharacter(personnage));
    }

    @Test
    void accueilRespecteLaCapaciteMaximale() {
        TestBatiment batiment = new TestBatiment();
        batiment.open();

        for (int i = 0; i < batiment.getCapacity(); i++) {
            assertTrue(batiment.welcome(personnage("P" + i)));
        }

        assertFalse(batiment.welcome(personnage("Trop")));
        assertEquals(batiment.getCapacity(), batiment.getCharacterCount());
    }

    @Test
    void affichageContientLesCaracteristiquesDuBatimentEtDeSesOccupants() {
        TestBatiment batiment = new TestBatiment();
        batiment.open();
        batiment.dirty();
        Npc personnage = new Reindeer("A", Gender.FEMALE, 8, 2, 3, 4, false);
        assertTrue(batiment.welcome(personnage));

        String affichage = batiment.displayCharacteristics();

        assertTrue(affichage.contains("Superficie : 10.0"));
        assertTrue(affichage.contains("Capacité : 10"));
        assertTrue(affichage.contains("Propreté : FAIR"));
        assertTrue(affichage.contains("Ouvert : oui"));
        assertTrue(affichage.contains("Présents : 1"));
        assertTrue(affichage.contains("nom='A'"));
        assertTrue(affichage.contains("sexe=FEMALE"));
        assertTrue(affichage.contains("age=8"));
        assertTrue(affichage.contains("indicateurFaim=2"));
        assertTrue(affichage.contains("indicateurFatigue=3"));
        assertTrue(affichage.contains("indicateurMagie=4"));
        assertEquals(1, batiment.getCharacters().size());
    }

    @Test
    void transfertRestaurePersonnageSiDestinationRefuse() {
        TestBatiment origine = new TestBatiment();
        TestBatiment destinationFermee = new TestBatiment();
        Npc personnage = personnage("A");
        origine.open();
        assertTrue(origine.welcome(personnage));

        assertFalse(origine.transfer(personnage, destinationFermee));
        assertTrue(origine.getCharacters().contains(personnage));
        assertTrue(destinationFermee.getCharacters().isEmpty());
    }

    @Test
    void entretienReussitSeulementSiBatimentEstSaleEtVide() {
        TestBatiment batiment = new TestBatiment();
        assertFalse(batiment.maintain());

        batiment.dirty();
        batiment.dirty();
        batiment.open();
        Npc personnage = personnage("A");
        assertTrue(batiment.welcome(personnage));
        assertFalse(batiment.maintain());

        assertTrue(batiment.leave(personnage));
        assertTrue(batiment.maintain());
        assertEquals(Cleanliness.GOOD, batiment.getCleanliness());
    }

}
