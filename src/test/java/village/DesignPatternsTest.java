package village;

import buildings.types.Workshop;
import buildings.types.Shop;
import buildings.types.CandyShop;
import buildings.types.MagicSchool;
import org.junit.jupiter.api.Test;
import characters.Gender;
import characters.creatures.Reindeer;
import characters.humanoids.Elf;

import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

class DesignPatternsTest {

    @Test
    void observerIsNotifiedWhenRandomEventsRun() {
        Village village = new Village("Pôle Nord", 5000, 200, 500, 0);
        AtomicInteger notifications = new AtomicInteger(0);
        VillageObserver observer = v -> notifications.incrementAndGet();

        village.addObserver(observer);
        village.runRandomEvents();
        assertEquals(1, notifications.get());

        village.removeObserver(observer);
        village.runRandomEvents();
        assertEquals(1, notifications.get());
    }

    @Test
    void transferCommandExecutesAndUndoesTransfer() {
        Village village = new Village("Pôle Nord", 5000, 200, 500, 0);
        Workshop workshop = new Workshop();
        Shop shop = new Shop();
        workshop.open();
        shop.open();
        village.addBuilding(workshop, "Atelier");
        village.addBuilding(shop, "Boutique");

        Elf alix = new Elf("Alix", Gender.FEMALE, 25, 0, 0, 10, false);
        workshop.welcome(alix);

        SantaCommand command = new TransferCommand(Santa.getInstance(), village, alix, workshop, shop);
        assertTrue(command.execute());
        assertTrue(shop.getCharacters().contains(alix));
        assertFalse(workshop.getCharacters().contains(alix));

        command.undo();
        assertTrue(workshop.getCharacters().contains(alix));
        assertFalse(shop.getCharacters().contains(alix));
    }

    @Test
    void autoPlayStrategiesChooseAppropriateActions() {
        Village village = new Village("Pôle Nord", 5000, 200, 500, 0);
        CandyShop candyShop = new CandyShop();
        Workshop workshop = new Workshop();
        candyShop.open();
        workshop.open();
        village.addBuilding(candyShop, "Confiserie");
        village.addBuilding(workshop, "Atelier");

        Elf hungryLutin = new Elf("Alix", Gender.FEMALE, 25, 85, 0, 10, false);
        workshop.welcome(hungryLutin);

        AutoPlayStrategy balanced = new BalancedAutoStrategy();
        SantaCommand saveCmd = balanced.chooseNextAction(village, Santa.getInstance());
        assertNotNull(saveCmd);
        assertTrue(saveCmd.execute());
        assertTrue(candyShop.getCharacters().contains(hungryLutin));

        Village speedrunVillage = new Village("Pôle Nord", 5000, 200, 500, 0);
        CandyShop candy2 = new CandyShop();
        Workshop workshop2 = new Workshop();
        candy2.open();
        workshop2.open();
        speedrunVillage.addBuilding(candy2, "Confiserie");
        speedrunVillage.addBuilding(workshop2, "Atelier");

        Elf restedLutin = new Elf("Balthazar", Gender.MALE, 30, 0, 0, 10, false);
        candy2.welcome(restedLutin);
        AutoPlayStrategy speedrun = new SpeedrunAutoStrategy();
        SantaCommand workCmd = speedrun.chooseNextAction(speedrunVillage, Santa.getInstance());
        assertNotNull(workCmd);
        assertTrue(workCmd.execute());
        assertTrue(workshop2.getCharacters().contains(restedLutin));
    }

    @Test
    void strategiesDoNotSendNonFantasticCharactersToMagicSchool() {
        Village village = new Village("Pôle Nord", 5000, 200, 500, 0);
        CandyShop candyShop = new CandyShop();
        MagicSchool magicSchool = new MagicSchool();
        candyShop.open();
        magicSchool.open();
        village.addBuilding(candyShop, "Confiserie");
        village.addBuilding(magicSchool, "École de Magie");

        Reindeer reindeer = new Reindeer("Rudolph", Gender.MALE, 6, 0, 0, 10, false);
        candyShop.welcome(reindeer);

        assertNull(new BalancedAutoStrategy().chooseNextAction(village, Santa.getInstance()));
        assertNull(new SpeedrunAutoStrategy().chooseNextAction(village, Santa.getInstance()));
    }
}
