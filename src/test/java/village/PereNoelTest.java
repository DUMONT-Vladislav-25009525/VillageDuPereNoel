package village;

import batiments.types.Atelier;
import batiments.types.Boutique;
import batiments.types.Enclos;
import org.junit.jupiter.api.Test;
import personnages.Sexe;
import personnages.creatures.Renne;
import personnages.humanoides.Lutin;

import static org.junit.jupiter.api.Assertions.*;

class PereNoelTest {

    @Test
    void pereNoelIsSingleton() {
        PereNoel p1 = PereNoel.getInstance();
        PereNoel p2 = PereNoel.getInstance();

        assertNotNull(p1);
        assertSame(p1, p2);
    }

    @Test
    void requestMaintenanceOnlyWorksWhenDirtyAndEmpty() {
        PereNoel pereNoel = PereNoel.getInstance();
        Atelier workshop = new Atelier();
        workshop.ouvrir();

        assertFalse(pereNoel.requestMaintenance(workshop));

        workshop.salir();
        workshop.salir();

        assertTrue(pereNoel.requestMaintenance(workshop));
    }

    @Test
    void transferCharacterMovesCharacter() {
        PereNoel pereNoel = PereNoel.getInstance();
        Atelier workshop = new Atelier();
        Boutique shop = new Boutique();
        workshop.ouvrir();
        shop.ouvrir();

        Lutin lutin = new Lutin("Alix", Sexe.FEMME, 25, 0, 0, 10, false);
        workshop.accueillir(lutin);

        boolean success = pereNoel.transferCharacter(lutin, workshop, shop);

        assertTrue(success);
        assertFalse(workshop.getPersonnages().contains(lutin));
        assertTrue(shop.getPersonnages().contains(lutin));
    }

    @Test
    void refusedTransferKeepsCharacterInOrigin() {
        PereNoel pereNoel = PereNoel.getInstance();
        Enclos enclosure = new Enclos();
        Atelier workshop = new Atelier();
        enclosure.ouvrir();
        workshop.ouvrir();

        Renne reindeer = new Renne("Rudolph", Sexe.HOMME, 12, 0, 0, 15, false);
        enclosure.accueillir(reindeer);

        assertFalse(pereNoel.transferCharacter(reindeer, enclosure, enclosure));
        assertFalse(pereNoel.transferCharacter(reindeer, enclosure, workshop));
        assertTrue(enclosure.getPersonnages().contains(reindeer));
        assertFalse(workshop.getPersonnages().contains(reindeer));
    }

    @Test
    void nullBuildingThrowsException() {
        PereNoel pereNoel = PereNoel.getInstance();

        assertThrows(IllegalArgumentException.class, () -> pereNoel.examineBuilding(null));
        assertThrows(IllegalArgumentException.class, () -> pereNoel.requestMaintenance(null));
    }

    @Test
    void nullTransferArgumentsThrowException() {
        PereNoel pereNoel = PereNoel.getInstance();
        Atelier workshop = new Atelier();
        Boutique shop = new Boutique();
        Lutin lutin = new Lutin("Alix", Sexe.FEMME, 25, 0, 0, 10, false);

        assertThrows(IllegalArgumentException.class, () -> pereNoel.transferCharacter(null, workshop, shop));
        assertThrows(IllegalArgumentException.class, () -> pereNoel.transferCharacter(lutin, null, shop));
        assertThrows(IllegalArgumentException.class, () -> pereNoel.transferCharacter(lutin, workshop, null));
    }
}
