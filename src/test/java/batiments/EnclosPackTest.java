package batiments;

import batiments.types.Enclos;
import org.junit.jupiter.api.Test;
import personnages.Sexe;
import personnages.creatures.Renne;
import personnages.creatures.lycanthropes.AlphaCouple;
import personnages.creatures.lycanthropes.Lycanthrope;
import personnages.creatures.lycanthropes.Pack;
import personnages.creatures.lycanthropes.Rank;

import static org.junit.jupiter.api.Assertions.*;

class EnclosPackTest {

    @Test
    void enclosAcceptsOnePackAndRefusesSecondPack() {
        Enclos enclos = new Enclos(true);
        Pack north = new Pack("North");
        Pack south = new Pack("South");

        assertTrue(enclos.attacherMeute(north));
        assertEquals(north, enclos.getPack());
        assertFalse(enclos.attacherMeute(south));
        assertFalse(enclos.attacherMeute(north));
    }

    @Test
    void enclosRefusesLycanthropeFromAnotherPackAndSyncsOnAddAndRemove() {
        Enclos enclos = new Enclos(true);
        Pack north = new Pack("North");
        Pack south = new Pack("South");
        enclos.attacherMeute(north);

        Lycanthrope wolf1 = new Lycanthrope("Fenrir", Sexe.HOMME, 30, 0, 0, 10, false);
        Lycanthrope outsider = new Lycanthrope("Shadow", Sexe.HOMME, 32, 0, 0, 10, false);
        south.add(outsider);

        assertTrue(enclos.accueillir(wolf1));
        assertEquals(north, wolf1.getPack());
        assertTrue(north.getMembers().contains(wolf1));

        assertFalse(enclos.accueillir(outsider));
        assertEquals(south, outsider.getPack());
        assertFalse(enclos.getPersonnages().contains(outsider));

        assertTrue(enclos.quitter(wolf1));
        assertNull(wolf1.getPack());
        assertFalse(north.getMembers().contains(wolf1));
    }

    @Test
    void enclosSyncsTransferAndProtectsAlphaCouple() {
        Enclos origin = new Enclos(true);
        Enclos destination = new Enclos(true);
        Pack north = new Pack("North");
        origin.attacherMeute(north);

        Lycanthrope male = new Lycanthrope("Fenrir", Sexe.HOMME, 30, 0, 0, 10, false);
        Lycanthrope female = new Lycanthrope("Luna", Sexe.FEMME, 28, 0, 0, 10, false);
        Lycanthrope beta = new Lycanthrope("Crocs", Sexe.HOMME, 25, 0, 0, 10, false);

        assertTrue(origin.accueillir(male));
        assertTrue(origin.accueillir(female));
        assertTrue(origin.accueillir(beta));
        north.assignRank(male, Rank.ALPHA);
        AlphaCouple.form(north);

        assertThrows(IllegalStateException.class, () -> origin.quitter(male));
        assertThrows(IllegalStateException.class, () -> origin.transferer(female, destination));

        assertTrue(origin.transferer(beta, destination));
        assertFalse(north.getMembers().contains(beta));
        assertNull(beta.getPack());
        assertTrue(destination.getPersonnages().contains(beta));
    }

    @Test
    void enclosWithNonLycanthropeRefusesPackAttachmentAndDisplaysDetails() {
        Enclos enclos = new Enclos(true);
        Renne rudolph = new Renne("Rudolph", Sexe.HOMME, 6, 0, 0, 10, false);
        assertTrue(enclos.accueillir(rudolph));

        Pack north = new Pack("North");
        assertFalse(enclos.attacherMeute(north));
        assertTrue(enclos.afficherCaracteristiques().contains("Meute : aucune"));
    }

    @Test
    void samePackCannotBeAttachedToTwoEnclosuresAndTransferBetweenPacksWorks() {
        Enclos first = new Enclos(true);
        Enclos second = new Enclos(true);
        Pack north = new Pack("North");
        Pack south = new Pack("South");

        assertTrue(first.attacherMeute(north));
        assertFalse(second.attacherMeute(north));
        assertTrue(second.attacherMeute(south));

        Lycanthrope beta = new Lycanthrope("Crocs", Sexe.HOMME, 25, 0, 0, 10, false);
        assertTrue(first.accueillir(beta));
        assertEquals(north, beta.getPack());

        assertTrue(first.transferer(beta, second));
        assertFalse(north.getMembers().contains(beta));
        assertEquals(south, beta.getPack());
        assertTrue(south.getMembers().contains(beta));

        south.assignRank(beta, Rank.BETA);
        Enclos closed = new Enclos(false);
        assertFalse(second.transferer(beta, closed));
        assertEquals(south, beta.getPack());
        assertEquals(Rank.BETA, beta.getRank());
    }
}
