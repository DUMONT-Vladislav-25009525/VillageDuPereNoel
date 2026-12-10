package village;

import buildings.types.Workshop;
import buildings.types.Chalet;
import buildings.types.CandyShop;
import org.junit.jupiter.api.Test;
import characters.NoiseLevel;
import characters.DeadlyEncounter;
import characters.Gender;
import characters.creatures.werewolves.Werewolf;
import characters.humanoids.VisitingChild;
import characters.humanoids.ChristmasFairy;
import characters.humanoids.Elf;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;

class SimulationIntegrationTest {

    private static Random randomFixe(double valeur) {
        return new Random() {
            @Override
            public double nextDouble() {
                return valeur;
            }
        };
    }

    @Test
    void bruyanceEtRencontreFunebreImpactentLaMagieEtLaDefaiteDuVillage() {
        Village village = new Village("Pôle Nord", 5000, 200, 300, 40);
        CandyShop confiserie = new CandyShop();
        confiserie.open();
        assertTrue(village.addBuilding(confiserie));

        Werewolf lycan = new Werewolf("Fenrir", Gender.MALE, 45, 0, 0, 10, false);
        Elf lutin = new Elf("Alix", Gender.FEMALE, 25, 0, 0, 30, false);
        ChristmasFairy fee = new ChristmasFairy("Clochette", Gender.FEMALE, 80, 0, 0, 95, false);

        lutin.moveTo(confiserie);
        fee.moveTo(confiserie);
        lycan.moveTo(confiserie);

        assertEquals(NoiseLevel.QUIET, lutin.getNoiseLevel());
        assertEquals(135, village.calculateTotalMagic());
        assertFalse(village.isDefeat());

        // Tant que le lutin est calme (proba = 0.35), un tirage à 0.40 le laisse en vie
        DeadlyEncounter rencontre = new DeadlyEncounter(randomFixe(0.40));
        rencontre.occur(lutin, lycan);
        assertTrue(lutin.isAlive());

        // En émettant un son, le lutin devient bruyant (proba = 0.45) : le même tirage à 0.40 devient fatal
        lutin.emitSound();
        assertEquals(NoiseLevel.NOISY, lutin.getNoiseLevel());

        rencontre.occur(lutin, lycan);

        assertFalse(lutin.isAlive());
        assertFalse(confiserie.getCharacters().contains(lutin));
        assertEquals(15, fee.getMagic());
        assertEquals(10, lycan.getMagic());
        assertEquals(25, village.calculateTotalMagic());
        assertTrue(village.isDefeat());
    }

    @Test
    void mortParFaimDansUnBatimentEvinceLePersonnageEtPermetLEntretien() {
        CandyShop confiserie = new CandyShop();
        confiserie.open();
        confiserie.dirty();
        confiserie.dirty();

        VisitingChild enfant = new VisitingChild("Léo", Gender.MALE, 8, 65, 0, 20, false);
        enfant.moveTo(confiserie);
        // Entrée en confiserie : SE_DIVERTIR (+20 faim -> 85) puis SE_RESTAURER (-25 -> 60)
        assertTrue(enfant.isAlive());
        assertEquals(1, confiserie.getCharacterCount());
        assertFalse(Santa.getInstance().requestMaintenance(confiserie));

        // On amène sa faim à 85 : le prochain tour de simulation exécutera SE_DIVERTIR (+20 -> 100) avant SE_RESTAURER
        enfant.setHunger(85);
        assertDoesNotThrow(confiserie::simulationTurn);

        assertFalse(enfant.isAlive());
        assertNull(enfant.getLocation());
        assertEquals(0, confiserie.getCharacterCount());
        assertTrue(Santa.getInstance().requestMaintenance(confiserie));
    }

    @Test
    void entreeEnChaletAvecFaimCritiqueTueSansPlanterLaSuiteDesActivites() {
        Chalet chalet = new Chalet();
        chalet.open();

        VisitingChild enfant = new VisitingChild("Mia", Gender.FEMALE, 9, 85, 10, 10, false);
        assertDoesNotThrow(() -> enfant.moveTo(chalet));

        assertFalse(enfant.isAlive());
        assertNull(enfant.getLocation());
        assertTrue(chalet.getCharacters().isEmpty());
    }

    @Test
    void runRandomEventsSupporteLaMortParFaimOuFatigue() {
        Village village = new Village("Pôle Nord", 5000, 200, 500, 0);
        Workshop atelier = new Workshop();
        atelier.open();
        village.addBuilding(atelier);

        Elf lutin = new Elf("Épuisé", Gender.OTHER, 30, 89, 79, 20, false);
        assertTrue(atelier.welcome(lutin));
        assertTrue(lutin.isAlive());
        assertEquals(95, lutin.getHunger());
        assertEquals(95, lutin.getFatigue());

        assertDoesNotThrow(() -> {
            for (int i = 0; i < 20; i++) {
                village.runRandomEvents();
            }
        });
        assertFalse(lutin.isAlive());
        assertFalse(atelier.getCharacters().contains(lutin));
    }
}
