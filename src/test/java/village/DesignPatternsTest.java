package village;

import batiments.types.Atelier;
import batiments.types.Boutique;
import batiments.types.Confiserie;
import batiments.types.EcoleMagie;
import org.junit.jupiter.api.Test;
import personnages.Sexe;
import personnages.creatures.Renne;
import personnages.humanoides.Lutin;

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
        Atelier workshop = new Atelier();
        Boutique shop = new Boutique();
        workshop.ouvrir();
        shop.ouvrir();
        village.addBuilding(workshop, "Atelier");
        village.addBuilding(shop, "Boutique");

        Lutin alix = new Lutin("Alix", Sexe.FEMME, 25, 0, 0, 10, false);
        workshop.accueillir(alix);

        SantaCommand command = new TransferCommand(PereNoel.getInstance(), village, alix, workshop, shop);
        assertTrue(command.execute());
        assertTrue(shop.getPersonnages().contains(alix));
        assertFalse(workshop.getPersonnages().contains(alix));

        command.undo();
        assertTrue(workshop.getPersonnages().contains(alix));
        assertFalse(shop.getPersonnages().contains(alix));
    }

    @Test
    void autoPlayStrategiesChooseAppropriateActions() {
        Village village = new Village("Pôle Nord", 5000, 200, 500, 0);
        Confiserie candyShop = new Confiserie();
        Atelier workshop = new Atelier();
        candyShop.ouvrir();
        workshop.ouvrir();
        village.addBuilding(candyShop, "Confiserie");
        village.addBuilding(workshop, "Atelier");

        Lutin hungryLutin = new Lutin("Alix", Sexe.FEMME, 25, 85, 0, 10, false);
        workshop.accueillir(hungryLutin);

        AutoPlayStrategy balanced = new BalancedAutoStrategy();
        SantaCommand saveCmd = balanced.chooseNextAction(village, PereNoel.getInstance());
        assertNotNull(saveCmd);
        assertTrue(saveCmd.execute());
        assertTrue(candyShop.getPersonnages().contains(hungryLutin));

        Village speedrunVillage = new Village("Pôle Nord", 5000, 200, 500, 0);
        Confiserie candy2 = new Confiserie();
        Atelier workshop2 = new Atelier();
        candy2.ouvrir();
        workshop2.ouvrir();
        speedrunVillage.addBuilding(candy2, "Confiserie");
        speedrunVillage.addBuilding(workshop2, "Atelier");

        Lutin restedLutin = new Lutin("Balthazar", Sexe.HOMME, 30, 0, 0, 10, false);
        candy2.accueillir(restedLutin);
        AutoPlayStrategy speedrun = new SpeedrunAutoStrategy();
        SantaCommand workCmd = speedrun.chooseNextAction(speedrunVillage, PereNoel.getInstance());
        assertNotNull(workCmd);
        assertTrue(workCmd.execute());
        assertTrue(workshop2.getPersonnages().contains(restedLutin));
    }

    @Test
    void strategiesDoNotSendNonFantasticCharactersToMagicSchool() {
        Village village = new Village("Pôle Nord", 5000, 200, 500, 0);
        Confiserie candyShop = new Confiserie();
        EcoleMagie magicSchool = new EcoleMagie();
        candyShop.ouvrir();
        magicSchool.ouvrir();
        village.addBuilding(candyShop, "Confiserie");
        village.addBuilding(magicSchool, "École de Magie");

        Renne reindeer = new Renne("Rudolph", Sexe.HOMME, 6, 0, 0, 10, false);
        candyShop.accueillir(reindeer);

        assertNull(new BalancedAutoStrategy().chooseNextAction(village, PereNoel.getInstance()));
        assertNull(new SpeedrunAutoStrategy().chooseNextAction(village, PereNoel.getInstance()));
    }
}
