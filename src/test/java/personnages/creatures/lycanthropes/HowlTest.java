package personnages.creatures.lycanthropes;

import org.junit.jupiter.api.Test;
import personnages.Sexe;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HowlTest {
    private Lycanthrope createLycanthrope() {
        return new Lycanthrope("Loup", Sexe.HOMME, 30, 0, 0, 0, false);
    }

    @Test
    void storesItsTypeAndSender() {
        Lycanthrope sender = createLycanthrope();
        Howl howl = new Howl(HowlType.BELONGING, sender);

        assertEquals(HowlType.BELONGING, howl.getType());
        assertSame(sender, howl.getSender());
    }

    @Test
    void requiresBothTypeAndSender() {
        Lycanthrope sender = createLycanthrope();

        assertThrows(NullPointerException.class, () -> new Howl(null, sender));
        assertThrows(NullPointerException.class, () -> new Howl(HowlType.DOMINATION, null));
    }

    @Test
    void rejectsADeadSender() {
        Lycanthrope sender = createLycanthrope();
        sender.mourir();

        assertThrows(IllegalArgumentException.class, () -> new Howl(HowlType.AGGRESSION, sender));
    }

    @Test
    void solitaryLycanthropeHearsItsOwnHowl() {
        Lycanthrope sender = createLycanthrope();

        sender.howl(HowlType.SUBMISSION);

        assertEquals(HowlType.SUBMISSION, sender.getLastHeardHowl().getType());
        assertSame(sender, sender.getLastHeardHowl().getSender());
        assertFalse(sender.getLastHeardHowl().isResponse());
    }

    @Test
    void belongingHowlTriggersResponseWithoutInfiniteLoop() {
        Lycanthrope sender = new Lycanthrope("Alpha", Sexe.HOMME, 30, 0, 0, 0, false);
        Lycanthrope receiver = new Lycanthrope("Beta", Sexe.FEMME, 28, 0, 0, 0, false);
        Pack pack = new Pack("North");
        pack.add(sender);
        pack.add(receiver);

        assertDoesNotThrow(() -> sender.howl(HowlType.BELONGING));

        assertNotNull(sender.getLastHeardHowl());
        assertEquals(HowlType.BELONGING, sender.getLastHeardHowl().getType());
        assertTrue(sender.getLastHeardHowl().isResponse());
        assertSame(receiver, sender.getLastHeardHowl().getSender());
    }

    @Test
    void deadLycanthropeIgnoresHowlWithoutException() {
        Lycanthrope sender = createLycanthrope();
        Lycanthrope dead = new Lycanthrope("Dead", Sexe.FEMME, 35, 0, 0, 0, false);
        Pack pack = new Pack("North");
        pack.add(sender);
        pack.add(dead);
        dead.mourir();

        Howl howl = new Howl(HowlType.BELONGING, sender);
        assertDoesNotThrow(() -> dead.hear(howl));
        assertNull(dead.getLastHeardHowl());
    }
}
