package personnages.creatures.lycanthropes;

import org.junit.jupiter.api.Test;
import personnages.Sexe;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PackTest {
    private Lycanthrope createLycanthrope(String name) {
        return new Lycanthrope(name, Sexe.HOMME, 30, 0, 0, 0, false);
    }

    @Test
    void requiresANonBlankName() {
        assertThrows(IllegalArgumentException.class, () -> new Pack(null));
        assertThrows(IllegalArgumentException.class, () -> new Pack(" "));
    }

    @Test
    void addAndRemoveKeepMembershipInSync() {
        Pack pack = new Pack("North");
        Lycanthrope lycanthrope = createLycanthrope("A");

        assertTrue(pack.add(lycanthrope));
        assertEquals(pack, lycanthrope.getPack());
        assertTrue(pack.getMembers().contains(lycanthrope));

        assertTrue(pack.remove(lycanthrope));
        assertNull(lycanthrope.getPack());
        assertNull(lycanthrope.getRank());
        assertFalse(pack.getMembers().contains(lycanthrope));
        assertFalse(pack.remove(lycanthrope));
    }

    @Test
    void duplicateAddIsRejectedAndAddingToAnotherPackMovesMember() {
        Pack firstPack = new Pack("North");
        Pack secondPack = new Pack("South");
        Lycanthrope lycanthrope = createLycanthrope("A");
        firstPack.add(lycanthrope);

        assertFalse(firstPack.add(lycanthrope));
        assertTrue(secondPack.add(lycanthrope));
        assertFalse(firstPack.getMembers().contains(lycanthrope));
        assertTrue(secondPack.getMembers().contains(lycanthrope));
        assertEquals(secondPack, lycanthrope.getPack());
    }

    @Test
    void ranksCanOnlyBeAssignedToMembersAndAreClearedWhenLeaving() {
        Pack pack = new Pack("North");
        Lycanthrope member = createLycanthrope("A");
        Lycanthrope outsider = createLycanthrope("B");

        assertThrows(IllegalStateException.class, () -> pack.assignRank(outsider, Rank.ALPHA));
        assertThrows(IllegalArgumentException.class, () -> pack.assignRank(member, null));

        pack.add(member);
        pack.assignRank(member, Rank.ALPHA);
        assertEquals(Rank.ALPHA, member.getRank());

        pack.remove(member);
        assertNull(member.getRank());
    }

    @Test
    void broadcastReachesLivingMembersAndRemovesDeadMembers() {
        Pack pack = new Pack("North");
        Lycanthrope sender = createLycanthrope("Sender");
        Lycanthrope recipient = createLycanthrope("Recipient");
        Lycanthrope deadMember = createLycanthrope("Dead");
        pack.add(sender);
        pack.add(recipient);
        pack.add(deadMember);
        pack.assignRank(deadMember, Rank.ALPHA);
        deadMember.mourir();

        sender.howl(HowlType.BELONGING);

        assertEquals(HowlType.BELONGING, sender.getLastHeardHowl().getType());
        assertEquals(HowlType.BELONGING, recipient.getLastHeardHowl().getType());
        assertNull(deadMember.getLastHeardHowl());
        assertFalse(pack.getMembers().contains(deadMember));
        assertNull(deadMember.getPack());
        assertNull(deadMember.getRank());
    }

    @Test
    void membersListCannotBeModifiedDirectly() {
        Pack pack = new Pack("North");
        Lycanthrope member = createLycanthrope("A");
        pack.add(member);

        assertThrows(UnsupportedOperationException.class, () -> pack.getMembers().clear());
    }

    @Test
    void hasBothSexesAliveAndDissolveWorkCorrectly() {
        Pack pack = new Pack("North");
        Lycanthrope male = new Lycanthrope("M", Sexe.HOMME, 30, 0, 0, 0, false);
        Lycanthrope female = new Lycanthrope("F", Sexe.FEMME, 30, 0, 0, 0, false);

        pack.add(male);
        assertFalse(pack.hasBothSexesAlive());

        pack.add(female);
        assertTrue(pack.hasBothSexesAlive());

        pack.dissolve();
        assertTrue(pack.isDissolved());
        assertTrue(pack.getMembers().isEmpty());
        assertNull(male.getPack());
        assertNull(female.getPack());
        assertThrows(IllegalStateException.class, () -> pack.add(male));
    }

    @Test
    void alphaCoupleDisplaysDetailsAndRemovingLastMaleDissolvesPack() {
        Pack pack = new Pack("North");
        Lycanthrope male = new Lycanthrope("Fenrir", Sexe.HOMME, 30, 0, 0, 10, false);
        Lycanthrope female = new Lycanthrope("Luna", Sexe.FEMME, 28, 0, 0, 10, false);
        pack.add(male);
        pack.add(female);

        pack.assignRank(male, Rank.ALPHA);
        AlphaCouple.form(pack);
        assertNotNull(pack.getAlphaCouple());
        assertEquals(Rank.ALPHA, male.getRank());
        assertEquals(Rank.ALPHA, female.getRank());

        String details = pack.afficherCaracteristiques();
        assertTrue(details.contains("North"));
        assertTrue(details.contains("Fenrir & Luna"));

        assertTrue(pack.remove(male));
        assertTrue(pack.isDissolved());
        assertNull(pack.getAlphaCouple());
    }
}
