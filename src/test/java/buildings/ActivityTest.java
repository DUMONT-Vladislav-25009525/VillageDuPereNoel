package buildings;

import buildings.types.Chalet;
import buildings.types.CandyShop;
import org.junit.jupiter.api.Test;
import characters.humanoids.VisitingChild;
import characters.humanoids.Elf;
import characters.Gender;

import static org.junit.jupiter.api.Assertions.*;

class ActivityTest {

    @Test
    void lesActivitesProfessionnellesEtFantastiquesSortentDuReposEtAugmententLaMagie() {
        Elf lutin = new Elf("L", Gender.OTHER, 10, 0, 0, 0, false);

        lutin.rest();
        Activity.WORK.execute(lutin);
        assertFalse(lutin.isResting());
        assertEquals(8, lutin.getMagic());

        lutin.rest();
        Activity.ENTERTAIN.execute(lutin);
        assertFalse(lutin.isResting());
        assertEquals(9, lutin.getMagic());

        lutin.rest();
        Activity.FANTASTIC_BEHAVIOR.execute(lutin);
        assertFalse(lutin.isResting());
        assertEquals(20, lutin.getMagic());
    }

    @Test
    void unEnfantSeDivertitDansUneConfiserieEtPendantChaqueTour() {
        CandyShop confiserie = new CandyShop();
        confiserie.open();
        VisitingChild enfant = new VisitingChild("E", Gender.OTHER, 8, 25, 0, 0, false);

        assertTrue(confiserie.welcome(enfant));
        assertEquals(40, enfant.getMagic());
        assertEquals(20, enfant.getHunger());

        confiserie.simulationTurn();
        assertEquals(80, enfant.getMagic());
    }

    @Test
    void unEnfantSeDivertitPuisSeReposeDansUnChalet() {
        Chalet chalet = new Chalet();
        chalet.open();
        VisitingChild enfant = new VisitingChild("E", Gender.OTHER, 8, 0, 0, 0, false);

        assertTrue(chalet.welcome(enfant));

        assertEquals(36, enfant.getMagic());
        assertTrue(enfant.isResting());
    }
}
