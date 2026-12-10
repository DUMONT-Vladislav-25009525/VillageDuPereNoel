package characters.creatures.werewolves;

import org.junit.jupiter.api.Test;
import buildings.Activity;
import characters.Humanoid;
import characters.Gender;
import characters.humanoids.Human;

import java.util.Optional;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class WerewolfTest {
    private Werewolf createLycanthrope(String name) {
        return new Werewolf(name, Gender.MALE, 30, 2, 3, 0, false);
    }

    @Test
    void levelUsesAgeStrengthDominationFactorAndRank() {
        Werewolf lycanthrope = new Werewolf(
                "A", Gender.MALE, 30, 2, 3, 0, false, 50, 0.75);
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
        Werewolf lycanthrope = createLycanthrope("A");

        assertEquals(AgeCategory.ADULT, lycanthrope.getAgeCategory());
        lycanthrope.setAge(60);
        assertEquals(AgeCategory.OLD, lycanthrope.getAgeCategory());
    }

    @Test
    void otherSexIsRejected() {
        assertThrows(IllegalArgumentException.class,
                () -> new Werewolf("A", Gender.OTHER, 30, 0, 0, 0, false));
    }

    @Test
    void solitaryLycanthropeHasNoRankOrPack() {
        Werewolf lycanthrope = createLycanthrope("A");

        assertNull(lycanthrope.getRank());
        assertNull(lycanthrope.getPack());
        Pack pack = new Pack("North");
        assertThrows(IllegalStateException.class, () -> pack.assignRank(lycanthrope, Rank.ALPHA));
        assertTrue(lycanthrope.getCharacteristics().contains("Rang : Aucun"));
        assertTrue(lycanthrope.getCharacteristics().contains("Meute : Aucune"));
    }

    @Test
    void strengthAndImpetuosityMustStayWithinTheirRanges() {
        Werewolf lycanthrope = createLycanthrope("A");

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
        Werewolf lycanthrope = createLycanthrope("A");
        lycanthrope.rest();

        Activity.FANTASTIC_BEHAVIOR.execute(lycanthrope);

        assertFalse(lycanthrope.isResting());
        assertEquals(20, lycanthrope.getMagic());
    }

    @Test
    void leavingPackRemovesLycanthropeFromBothSides() {
        Werewolf lycanthrope = createLycanthrope("A");
        Pack pack = new Pack("North");
        pack.add(lycanthrope);

        lycanthrope.leavePack();

        assertNull(lycanthrope.getPack());
        assertFalse(pack.getMembers().contains(lycanthrope));
    }

    @Test
    void howlIsDeliveredToEveryPackMemberIncludingSender() {
        Werewolf sender = createLycanthrope("A");
        Werewolf receiver = createLycanthrope("B");
        Pack pack = new Pack("North");
        pack.add(sender);
        pack.add(receiver);

        sender.howl(HowlType.DOMINATION);

        assertSame(sender.getLastHeardHowl(), receiver.getLastHeardHowl());
        assertEquals(HowlType.DOMINATION, receiver.getLastHeardHowl().getType());
    }

    @Test
    void transformationCreatesHumanWithInheritedCharacteristics() {
        Werewolf lycanthrope = createLycanthrope("A");

        Human human = lycanthrope.transformIntoHuman();

        assertEquals(lycanthrope.getName(), human.getName());
        assertEquals(lycanthrope.getGender(), human.getGender());
        assertEquals(lycanthrope.getAge(), human.getAge());
        assertTrue(human instanceof Humanoid);
    }

    @Test
    void transformationRemovesLycanthropeFromPack() {
        Werewolf lycanthrope = createLycanthrope("A");
        Pack pack = new Pack("North");
        pack.add(lycanthrope);

        lycanthrope.transformIntoHuman();

        assertNull(lycanthrope.getPack());
        assertFalse(pack.getMembers().contains(lycanthrope));
        assertFalse(lycanthrope.isAlive());
    }

    @Test
    void transformIntoHumanThrowsWhenDead() {
        Werewolf lycanthrope = createLycanthrope("Dead");
        lycanthrope.die();

        assertThrows(IllegalStateException.class, lycanthrope::transformIntoHuman);
    }

    @Test
    void transformReturnsEmptyWhenDead() {
        Werewolf dead = createLycanthrope("Dead");
        dead.die();
        assertTrue(dead.transform().isEmpty());
    }

    @Test
    void transformRespectsProbabilityWithRandom() {
        Werewolf strong = new Werewolf("Strong", Gender.MALE, 30, 0, 0, 0, false, 75, 0.5);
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
        assertTrue(strong.isAlive());

        Optional<Human> transformed = strong.transform(lowRoll);
        assertTrue(transformed.isPresent());
        assertFalse(strong.isAlive());
        assertEquals("Strong", transformed.get().getName());
    }
}
