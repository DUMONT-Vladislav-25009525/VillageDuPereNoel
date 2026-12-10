package buildings;

import buildings.types.Enclosure;
import org.junit.jupiter.api.Test;
import characters.Gender;
import characters.creatures.Reindeer;
import characters.creatures.werewolves.AlphaCouple;
import characters.creatures.werewolves.Werewolf;
import characters.creatures.werewolves.Pack;
import characters.creatures.werewolves.Rank;

import static org.junit.jupiter.api.Assertions.*;

class EnclosurePackTest {

    @Test
    void enclosAcceptsOnePackAndRefusesSecondPack() {
        Enclosure enclos = new Enclosure(true);
        Pack north = new Pack("North");
        Pack south = new Pack("South");

        assertTrue(enclos.attachPack(north));
        assertEquals(north, enclos.getPack());
        assertFalse(enclos.attachPack(south));
        assertFalse(enclos.attachPack(north));
    }

    @Test
    void enclosRefusesLycanthropeFromAnotherPackAndSyncsOnAddAndRemove() {
        Enclosure enclos = new Enclosure(true);
        Pack north = new Pack("North");
        Pack south = new Pack("South");
        enclos.attachPack(north);

        Werewolf wolf1 = new Werewolf("Fenrir", Gender.MALE, 30, 0, 0, 10, false);
        Werewolf outsider = new Werewolf("Shadow", Gender.MALE, 32, 0, 0, 10, false);
        south.add(outsider);

        assertTrue(enclos.welcome(wolf1));
        assertEquals(north, wolf1.getPack());
        assertTrue(north.getMembers().contains(wolf1));

        assertFalse(enclos.welcome(outsider));
        assertEquals(south, outsider.getPack());
        assertFalse(enclos.getCharacters().contains(outsider));

        assertTrue(enclos.leave(wolf1));
        assertNull(wolf1.getPack());
        assertFalse(north.getMembers().contains(wolf1));
    }

    @Test
    void enclosSyncsTransferAndProtectsAlphaCouple() {
        Enclosure origin = new Enclosure(true);
        Enclosure destination = new Enclosure(true);
        Pack north = new Pack("North");
        origin.attachPack(north);

        Werewolf male = new Werewolf("Fenrir", Gender.MALE, 30, 0, 0, 10, false);
        Werewolf female = new Werewolf("Luna", Gender.FEMALE, 28, 0, 0, 10, false);
        Werewolf beta = new Werewolf("Crocs", Gender.MALE, 25, 0, 0, 10, false);

        assertTrue(origin.welcome(male));
        assertTrue(origin.welcome(female));
        assertTrue(origin.welcome(beta));
        north.assignRank(male, Rank.ALPHA);
        AlphaCouple.form(north);

        assertThrows(IllegalStateException.class, () -> origin.leave(male));
        assertThrows(IllegalStateException.class, () -> origin.transfer(female, destination));

        assertTrue(origin.transfer(beta, destination));
        assertFalse(north.getMembers().contains(beta));
        assertNull(beta.getPack());
        assertTrue(destination.getCharacters().contains(beta));
    }

    @Test
    void enclosWithNonLycanthropeRefusesPackAttachmentAndDisplaysDetails() {
        Enclosure enclos = new Enclosure(true);
        Reindeer rudolph = new Reindeer("Rudolph", Gender.MALE, 6, 0, 0, 10, false);
        assertTrue(enclos.welcome(rudolph));

        Pack north = new Pack("North");
        assertFalse(enclos.attachPack(north));
        assertTrue(enclos.displayCharacteristics().contains("Meute : aucune"));
    }

    @Test
    void samePackCannotBeAttachedToTwoEnclosuresAndTransferBetweenPacksWorks() {
        Enclosure first = new Enclosure(true);
        Enclosure second = new Enclosure(true);
        Pack north = new Pack("North");
        Pack south = new Pack("South");

        assertTrue(first.attachPack(north));
        assertFalse(second.attachPack(north));
        assertTrue(second.attachPack(south));

        Werewolf beta = new Werewolf("Crocs", Gender.MALE, 25, 0, 0, 10, false);
        assertTrue(first.welcome(beta));
        assertEquals(north, beta.getPack());

        assertTrue(first.transfer(beta, second));
        assertFalse(north.getMembers().contains(beta));
        assertEquals(south, beta.getPack());
        assertTrue(south.getMembers().contains(beta));

        south.assignRank(beta, Rank.BETA);
        Enclosure closed = new Enclosure(false);
        assertFalse(second.transfer(beta, closed));
        assertEquals(south, beta.getPack());
        assertEquals(Rank.BETA, beta.getRank());
    }
}
