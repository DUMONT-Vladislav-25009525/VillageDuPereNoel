package characters.creatures.werewolves;

import org.junit.jupiter.api.Test;
import characters.Gender;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class HowlTest {
    private Werewolf createLycanthrope() {
        return new Werewolf("Loup", Gender.MALE, 30, 0, 0, 0, false);
    }

    @Test
    void storesItsTypeAndSender() {
        Werewolf sender = createLycanthrope();
        Howl howl = new Howl(HowlType.BELONGING, sender);

        assertEquals(HowlType.BELONGING, howl.getType());
        assertSame(sender, howl.getSender());
    }

    @Test
    void requiresBothTypeAndSender() {
        Werewolf sender = createLycanthrope();

        assertThrows(NullPointerException.class, () -> new Howl(null, sender));
        assertThrows(NullPointerException.class, () -> new Howl(HowlType.DOMINATION, null));
    }

    @Test
    void rejectsADeadSender() {
        Werewolf sender = createLycanthrope();
        sender.die();

        assertThrows(IllegalArgumentException.class, () -> new Howl(HowlType.AGGRESSION, sender));
    }

    @Test
    void solitaryLycanthropeHearsItsOwnHowl() {
        Werewolf sender = createLycanthrope();

        sender.howl(HowlType.SUBMISSION);

        assertEquals(HowlType.SUBMISSION, sender.getLastHeardHowl().getType());
        assertSame(sender, sender.getLastHeardHowl().getSender());
        assertFalse(sender.getLastHeardHowl().isResponse());
    }

    @Test
    void belongingHowlTriggersResponseWithoutInfiniteLoop() {
        Werewolf sender = new Werewolf("Alpha", Gender.MALE, 30, 0, 0, 0, false);
        Werewolf receiver = new Werewolf("Beta", Gender.FEMALE, 28, 0, 0, 0, false);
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
        Werewolf sender = createLycanthrope();
        Werewolf dead = new Werewolf("Dead", Gender.FEMALE, 35, 0, 0, 0, false);
        Pack pack = new Pack("North");
        pack.add(sender);
        pack.add(dead);
        dead.die();

        Howl howl = new Howl(HowlType.BELONGING, sender);
        assertDoesNotThrow(() -> dead.hear(howl));
        assertNull(dead.getLastHeardHowl());
    }
}
