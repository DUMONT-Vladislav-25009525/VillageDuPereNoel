package personnages.creatures;

import org.junit.jupiter.api.Test;
import personnages.Sexe;
import personnages.creatures.lycanthropes.Howl;
import personnages.creatures.lycanthropes.HowlType;
import personnages.creatures.lycanthropes.Lycanthrope;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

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
    }
}
