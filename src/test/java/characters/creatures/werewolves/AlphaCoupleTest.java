package characters.creatures.werewolves;

import org.junit.jupiter.api.Test;
import characters.Gender;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AlphaCoupleTest {
    private Werewolf createLycanthrope(String name, Gender gender, int age, int strength) {
        return new Werewolf(name, gender, age, 0, 0, 0, false, strength, 0.0);
    }

    @Test
    void formsWithTheStrongestAdultMaleAndFemale() {
        Pack pack = new Pack("North");
        Werewolf strongestMale = createLycanthrope("Strong male", Gender.MALE, 30, 80);
        Werewolf otherMale = createLycanthrope("Other male", Gender.MALE, 30, 60);
        Werewolf strongestFemale = createLycanthrope("Strong female", Gender.FEMALE, 30, 70);
        Werewolf youngFemale = createLycanthrope("Young female", Gender.FEMALE, 17, 100);
        pack.add(strongestMale);
        pack.add(otherMale);
        pack.add(strongestFemale);
        pack.add(youngFemale);
        pack.assignRank(strongestMale, Rank.ALPHA);

        AlphaCouple couple = AlphaCouple.form(pack);

        assertSame(strongestMale, couple.getMale());
        assertSame(strongestFemale, couple.getFemale());
        assertEquals(Rank.ALPHA, couple.getFemale().getRank());
    }

    @Test
    void requiresTheMaleButNotTheFemaleToHaveAlphaRank() {
        Pack pack = new Pack("North");
        Werewolf male = createLycanthrope("Male", Gender.MALE, 30, 80);
        Werewolf female = createLycanthrope("Female", Gender.FEMALE, 30, 70);
        pack.add(male);
        pack.add(female);

        assertThrows(IllegalArgumentException.class, () -> AlphaCouple.form(pack));

        pack.assignRank(male, Rank.ALPHA);
        AlphaCouple couple = new AlphaCouple(male, female);
        assertSame(female, couple.getFemale());
        assertEquals(Rank.ALPHA, female.getRank());
    }

    @Test
    void constructorRejectsSameSexPairs() {
        Werewolf firstMale = createLycanthrope("First male", Gender.MALE, 30, 80);
        Werewolf secondMale = createLycanthrope("Second male", Gender.MALE, 30, 70);
        Werewolf firstFemale = createLycanthrope("First female", Gender.FEMALE, 30, 80);
        Werewolf secondFemale = createLycanthrope("Second female", Gender.FEMALE, 30, 70);

        assertThrows(IllegalArgumentException.class, () -> new AlphaCouple(firstMale, secondMale));
        assertThrows(IllegalArgumentException.class, () -> new AlphaCouple(firstFemale, secondFemale));
    }

    @Test
    void constructorRejectsNullOrIdenticalMembers() {
        Werewolf member = createLycanthrope("Member", Gender.MALE, 30, 80);

        assertThrows(IllegalArgumentException.class, () -> new AlphaCouple(null, member));
        assertThrows(IllegalArgumentException.class, () -> new AlphaCouple(member, null));
        assertThrows(IllegalArgumentException.class, () -> new AlphaCouple(member, member));
    }

    @Test
    void constructorRejectsMembersFromDifferentPacks() {
        Pack malePack = new Pack("North");
        Pack femalePack = new Pack("South");
        Werewolf male = createLycanthrope("Male", Gender.MALE, 30, 80);
        Werewolf female = createLycanthrope("Female", Gender.FEMALE, 30, 70);
        malePack.add(male);
        femalePack.add(female);
        malePack.assignRank(male, Rank.ALPHA);

        assertThrows(IllegalArgumentException.class, () -> new AlphaCouple(male, female));
    }

    @Test
    void constructorRejectsDeadOrYoungMembers() {
        Pack pack = new Pack("North");
        Werewolf male = createLycanthrope("Male", Gender.MALE, 30, 80);
        Werewolf deadFemale = createLycanthrope("Dead female", Gender.FEMALE, 30, 70);
        Werewolf youngFemale = createLycanthrope("Young female", Gender.FEMALE, 17, 60);
        pack.add(male);
        pack.add(deadFemale);
        pack.add(youngFemale);
        pack.assignRank(male, Rank.ALPHA);
        deadFemale.die();

        assertThrows(IllegalArgumentException.class, () -> new AlphaCouple(male, deadFemale));
        assertThrows(IllegalArgumentException.class, () -> new AlphaCouple(male, youngFemale));
    }

    @Test
    void reconstitutesAfterDominanceWithTheHighestLevelAdultFemale() {
        Pack pack = new Pack("North");
        Werewolf oldMale = createLycanthrope("Old male", Gender.MALE, 30, 80);
        Werewolf newMale = createLycanthrope("New male", Gender.MALE, 30, 60);
        Werewolf oldFemale = createLycanthrope("Old female", Gender.FEMALE, 30, 70);
        Werewolf highestLevelFemale = createLycanthrope("Highest level", Gender.FEMALE, 30, 60);
        pack.add(oldMale);
        pack.add(newMale);
        pack.add(oldFemale);
        pack.add(highestLevelFemale);
        pack.assignRank(oldMale, Rank.ALPHA);
        pack.assignRank(highestLevelFemale, Rank.OMEGA);
        AlphaCouple oldCouple = AlphaCouple.form(oldMale);
        highestLevelFemale.setStrength(100);
        pack.assignRank(newMale, Rank.ALPHA);

        AlphaCouple newCouple = oldCouple.reconstituteAfterDominance(newMale);

        assertSame(newMale, newCouple.getMale());
        assertSame(highestLevelFemale, newCouple.getFemale());
        assertEquals(Rank.ALPHA, highestLevelFemale.getRank());
        assertEquals(Rank.BETA, oldMale.getRank());
        assertEquals(Rank.BETA, oldFemale.getRank());
    }

    @Test
    void failedReconstitutionDoesNotDemoteTheCurrentAlphaCouple() {
        Pack pack = new Pack("North");
        Werewolf oldMale = createLycanthrope("Old male", Gender.MALE, 30, 80);
        Werewolf newMale = createLycanthrope("New male", Gender.MALE, 30, 60);
        Werewolf onlyFemale = createLycanthrope("Only female", Gender.FEMALE, 30, 70);
        pack.add(oldMale);
        pack.add(newMale);
        pack.add(onlyFemale);
        pack.assignRank(oldMale, Rank.ALPHA);
        AlphaCouple oldCouple = AlphaCouple.form(oldMale);
        onlyFemale.die();
        pack.assignRank(newMale, Rank.ALPHA);

        assertThrows(IllegalStateException.class, () -> AlphaCouple.form(newMale));

        assertSame(oldCouple, pack.getAlphaCouple());
        assertEquals(Rank.ALPHA, oldMale.getRank());
        assertEquals(Rank.ALPHA, onlyFemale.getRank());
    }

    @Test
    void reproductionCreatesOneToSevenYoungWithTheAvailableRank() {
        Pack pack = new Pack("North");
        Werewolf male = createLycanthrope("Male", Gender.MALE, 30, 80);
        Werewolf female = createLycanthrope("Female", Gender.FEMALE, 30, 70);
        pack.add(male);
        pack.add(female);
        pack.assignRank(male, Rank.ALPHA);
        AlphaCouple couple = AlphaCouple.form(male);

        List<Werewolf> litter = couple.reproduce();

        assertTrue(litter.size() >= 1 && litter.size() <= 7);
        assertTrue(litter.stream().allMatch(young -> young.getAge() == 0 && young.getRank() == Rank.BETA));
        assertTrue(litter.stream().allMatch(young -> young.getPack() == pack));
    }

    @Test
    void newbornsAreGammaWhenThePackAlreadyHasBetas() {
        Pack pack = new Pack("North");
        Werewolf male = createLycanthrope("Male", Gender.MALE, 30, 80);
        Werewolf female = createLycanthrope("Female", Gender.FEMALE, 30, 70);
        Werewolf beta = createLycanthrope("Beta", Gender.FEMALE, 30, 40);
        pack.add(male);
        pack.add(female);
        pack.add(beta);
        pack.assignRank(male, Rank.ALPHA);
        pack.assignRank(beta, Rank.BETA);
        AlphaCouple couple = AlphaCouple.form(male);

        List<Werewolf> litter = couple.reproduce();

        assertTrue(litter.stream().allMatch(young -> young.getRank() == Rank.GAMMA));
    }

    @Test
    void leavingAlphaMaleReformsAlphaCoupleOrDissolvesWhenOnlyOneSexRemains() {
        Pack pack = new Pack("North");
        Werewolf alphaMale = createLycanthrope("AlphaM", Gender.MALE, 30, 90);
        Werewolf secondMale = createLycanthrope("BetaM", Gender.MALE, 30, 75);
        Werewolf alphaFemale = createLycanthrope("AlphaF", Gender.FEMALE, 30, 80);
        pack.add(alphaMale);
        pack.add(secondMale);
        pack.add(alphaFemale);
        pack.assignRank(alphaMale, Rank.ALPHA);
        AlphaCouple.form(alphaMale);

        alphaMale.leavePack();

        assertFalse(pack.isDissolved());
        assertNotNull(pack.getAlphaCouple());
        assertSame(secondMale, pack.getAlphaCouple().getMale());
        assertEquals(Rank.ALPHA, secondMale.getRank());

        secondMale.leavePack();
        assertTrue(pack.isDissolved());
        assertNull(pack.getAlphaCouple());
        assertNull(alphaFemale.getPack());
    }

    @Test
    void leavingAlphaFemaleReformsAlphaCoupleWithStrongestFemale() {
        Pack pack = new Pack("North");
        Werewolf alphaMale = createLycanthrope("AlphaM", Gender.MALE, 30, 90);
        Werewolf alphaFemale = createLycanthrope("AlphaF", Gender.FEMALE, 30, 80);
        Werewolf secondFemale = createLycanthrope("BetaF", Gender.FEMALE, 30, 70);
        pack.add(alphaMale);
        pack.add(alphaFemale);
        pack.add(secondFemale);
        pack.assignRank(alphaMale, Rank.ALPHA);
        AlphaCouple.form(alphaMale);

        alphaFemale.transformIntoHuman();

        assertFalse(pack.isDissolved());
        assertNotNull(pack.getAlphaCouple());
        assertSame(alphaMale, pack.getAlphaCouple().getMale());
        assertSame(secondFemale, pack.getAlphaCouple().getFemale());
        assertEquals(Rank.ALPHA, secondFemale.getRank());
    }
}