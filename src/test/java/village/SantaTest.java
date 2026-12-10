package village;

import buildings.types.Workshop;
import buildings.types.Shop;
import buildings.types.Enclosure;
import org.junit.jupiter.api.Test;
import characters.Gender;
import characters.creatures.Reindeer;
import characters.humanoids.Elf;

import static org.junit.jupiter.api.Assertions.*;

class SantaTest {

    @Test
    void pereNoelIsSingleton() {
        Santa p1 = Santa.getInstance();
        Santa p2 = Santa.getInstance();

        assertNotNull(p1);
        assertSame(p1, p2);
    }

    @Test
    void requestMaintenanceOnlyWorksWhenDirtyAndEmpty() {
        Santa santa = Santa.getInstance();
        Workshop workshop = new Workshop();
        workshop.open();

        assertFalse(santa.requestMaintenance(workshop));

        workshop.dirty();
        workshop.dirty();

        assertTrue(santa.requestMaintenance(workshop));
    }

    @Test
    void transferCharacterMovesCharacter() {
        Santa santa = Santa.getInstance();
        Workshop workshop = new Workshop();
        Shop shop = new Shop();
        workshop.open();
        shop.open();

        Elf lutin = new Elf("Alix", Gender.FEMALE, 25, 0, 0, 10, false);
        workshop.welcome(lutin);

        boolean success = santa.transferCharacter(lutin, workshop, shop);

        assertTrue(success);
        assertFalse(workshop.getCharacters().contains(lutin));
        assertTrue(shop.getCharacters().contains(lutin));
    }

    @Test
    void refusedTransferKeepsCharacterInOrigin() {
        Santa santa = Santa.getInstance();
        Enclosure enclosure = new Enclosure();
        Workshop workshop = new Workshop();
        enclosure.open();
        workshop.open();

        Reindeer reindeer = new Reindeer("Rudolph", Gender.MALE, 12, 0, 0, 15, false);
        enclosure.welcome(reindeer);

        assertFalse(santa.transferCharacter(reindeer, enclosure, enclosure));
        assertFalse(santa.transferCharacter(reindeer, enclosure, workshop));
        assertTrue(enclosure.getCharacters().contains(reindeer));
        assertFalse(workshop.getCharacters().contains(reindeer));
    }

    @Test
    void nullBuildingThrowsException() {
        Santa santa = Santa.getInstance();

        assertThrows(IllegalArgumentException.class, () -> santa.examineBuilding(null));
        assertThrows(IllegalArgumentException.class, () -> santa.requestMaintenance(null));
    }

    @Test
    void nullTransferArgumentsThrowException() {
        Santa santa = Santa.getInstance();
        Workshop workshop = new Workshop();
        Shop shop = new Shop();
        Elf lutin = new Elf("Alix", Gender.FEMALE, 25, 0, 0, 10, false);

        assertThrows(IllegalArgumentException.class, () -> santa.transferCharacter(null, workshop, shop));
        assertThrows(IllegalArgumentException.class, () -> santa.transferCharacter(lutin, null, shop));
        assertThrows(IllegalArgumentException.class, () -> santa.transferCharacter(lutin, workshop, null));
    }
}
