package personnages.creatures.lycanthropes;

import org.junit.jupiter.api.Test;
import batiments.Activite;
import personnages.Humanoide;
import personnages.Sexe;
import personnages.humanoides.Human;

import java.util.Optional;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LycanthropeTest {
    private Lycanthrope createLycanthrope(String name) {
        return new Lycanthrope(name, Sexe.HOMME, 30, 2, 3, 0, false);
    }

    @Test
    void levelUsesAgeStrengthDominationFactorAndRank() {
        Lycanthrope lycanthrope = new Lycanthrope(
                "A", Sexe.HOMME, 30, 2, 3, 0, false, 50, 0.75);
        lycanthrope.registerDominationExercised();
        lycanthrope.registerDominationExercised();
        lycanthrope.registerDominationSuffered();
        Pack pack = new Pack("North");
        pack.add(lycanthrope);
        pack.assignRank(lycanthrope, Rank.BETA);

        assertEquals(1, lycanthrope.getDominationFactor());
        assertEquals(77, lycanthrope.computeLevel());
    }

    @Test
    void ageCategoryIsDerivedFromTheInheritedAge() {
        Lycanthrope lycanthrope = createLycanthrope("A");

        assertEquals(AgeCategory.ADULT, lycanthrope.getAgeCategory());
        lycanthrope.setAge(60);
        assertEquals(AgeCategory.OLD, lycanthrope.getAgeCategory());
    }

    @Test
    void otherSexIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new Lycanthrope("A", Sexe.AUTRE, 30, 0, 0, 0, false));
    }

    @Test
    void solitaryLycanthropeHasNoRankOrPack() {
        Lycanthrope lycanthrope = createLycanthrope("A");

        assertNull(lycanthrope.getRank());
        assertNull(lycanthrope.getPack());
        Pack pack = new Pack("North");
        assertThrows(IllegalStateException.class, () -> pack.assignRank(lycanthrope, Rank.ALPHA));
        assertTrue(lycanthrope.getCharacteristics().contains("Rang : Aucun"));
        assertTrue(lycanthrope.getCharacteristics().contains("Meute : Aucune"));
    }

    @Test
    void strengthAndImpetuosityMustStayWithinTheirRanges() {
        Lycanthrope lycanthrope = createLycanthrope("A");

        lycanthrope.setStrength(0);
        lycanthrope.setStrength(100);
        lycanthrope.setImpetuosityFactor(0.0);
        lycanthrope.setImpetuosityFactor(1.0);

        assertThrows(IllegalArgumentException.class, () -> lycanthrope.setStrength(-1));
        assertThrows(IllegalArgumentException.class, () -> lycanthrope.setStrength(101));
        assertThrows(IllegalArgumentException.class, () -> lycanthrope.setImpetuosityFactor(-0.1));
        assertThrows(IllegalArgumentException.class, () -> lycanthrope.setImpetuosityFactor(1.1));
        assertThrows(IllegalArgumentException.class,
                () -> lycanthrope.setImpetuosityFactor(Double.NaN));
        assertThrows(IllegalArgumentException.class,
                () -> lycanthrope.setImpetuosityFactor(Double.POSITIVE_INFINITY));
    }

    @Test
    void fantasticalActivityUsesTheLycanthropeBehavior() {
        Lycanthrope lycanthrope = createLycanthrope("A");
        lycanthrope.seReposer();

        Activite.COMPORTEMENT_FANTASTIQUE.executer(lycanthrope);

        assertFalse(lycanthrope.isEnRepos());
        assertEquals(20, lycanthrope.getIndicateurMagie());
    }

    @Test
    void leavingPackRemovesLycanthropeFromBothSides() {
        Lycanthrope lycanthrope = createLycanthrope("A");
        Pack pack = new Pack("North");
        pack.add(lycanthrope);

        lycanthrope.leavePack();

        assertNull(lycanthrope.getPack());
        assertFalse(pack.getMembers().contains(lycanthrope));
    }

    @Test
    void howlIsDeliveredToEveryPackMemberIncludingSender() {
        Lycanthrope sender = createLycanthrope("A");
        Lycanthrope receiver = createLycanthrope("B");
        Pack pack = new Pack("North");
        pack.add(sender);
        pack.add(receiver);

        sender.howl(HowlType.DOMINATION);

        assertSame(sender.getLastHeardHowl(), receiver.getLastHeardHowl());
        assertEquals(HowlType.DOMINATION, receiver.getLastHeardHowl().getType());
    }

    @Test
    void transformationCreatesHumanWithInheritedCharacteristics() {
        Lycanthrope lycanthrope = createLycanthrope("A");

        Human human = lycanthrope.transformIntoHuman();

        assertEquals(lycanthrope.getNom(), human.getNom());
        assertEquals(lycanthrope.getSexe(), human.getSexe());
        assertEquals(lycanthrope.getAge(), human.getAge());
        assertTrue(human instanceof Humanoide);
    }

    @Test
    void transformationRemovesLycanthropeFromPack() {
        Lycanthrope lycanthrope = createLycanthrope("A");
        Pack pack = new Pack("North");
        pack.add(lycanthrope);

        lycanthrope.transformIntoHuman();

        assertNull(lycanthrope.getPack());
        assertFalse(pack.getMembers().contains(lycanthrope));
        assertFalse(lycanthrope.isEnVie());
    }

    @Test
    void transformIntoHumanThrowsWhenDead() {
        Lycanthrope lycanthrope = createLycanthrope("Dead");
        lycanthrope.mourir();

        assertThrows(IllegalStateException.class, lycanthrope::transformIntoHuman);
    }

    @Test
    void transformReturnsEmptyWhenDead() {
        Lycanthrope dead = createLycanthrope("Dead");
        dead.mourir();
        assertTrue(dead.transform().isEmpty());
    }

    @Test
    void transformRespectsProbabilityWithRandom() {
        Lycanthrope strong = new Lycanthrope("Strong", Sexe.HOMME, 30, 0, 0, 0, false, 75, 0.5);
        Random lowRoll = new Random() {
            @Override
            public double nextDouble() {
                return 0.0;
            }
        };
        Random highRoll = new Random() {
            @Override
            public double nextDouble() {
                return 0.99;
            }
        };

        assertTrue(strong.transform(highRoll).isEmpty());
        assertTrue(strong.isEnVie());

        Optional<Human> transformed = strong.transform(lowRoll);
        assertTrue(transformed.isPresent());
        assertFalse(strong.isEnVie());
        assertEquals("Strong", transformed.get().getNom());
    }
}
