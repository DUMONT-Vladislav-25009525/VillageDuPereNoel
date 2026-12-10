package personnages.creatures.lycanthropes;

import org.junit.jupiter.api.Test;
import personnages.Sexe;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class AlphaCoupleTest {
    private Lycanthrope createLycanthrope(String name, Sexe sexe, int age, int strength) {
        return new Lycanthrope(name, sexe, age, 0, 0, 0, false, strength, 0.0);
    }

    @Test
    void formsWithTheStrongestAdultMaleAndFemale() {
        Pack pack = new Pack("North");
        Lycanthrope strongestMale = createLycanthrope("Strong male", Sexe.HOMME, 30, 80);
        Lycanthrope otherMale = createLycanthrope("Other male", Sexe.HOMME, 30, 60);
        Lycanthrope strongestFemale = createLycanthrope("Strong female", Sexe.FEMME, 30, 70);
        Lycanthrope youngFemale = createLycanthrope("Young female", Sexe.FEMME, 17, 100);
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
        Lycanthrope male = createLycanthrope("Male", Sexe.HOMME, 30, 80);
        Lycanthrope female = createLycanthrope("Female", Sexe.FEMME, 30, 70);
        pack.add(male);
        pack.add(female);

        assertThrows(IllegalArgumentException.class, () -> AlphaCouple.form(pack));

        pack.assignRank(male, Rank.ALPHA);
        AlphaCouple couple = new AlphaCouple(male, female);
        assertSame(female, couple.getFemale());
        assertEquals(Rank.ALPHA, female.getRank());
    }

    @Test
    void reconstitutesAfterDominanceWithTheHighestLevelAdultFemale() {
        Pack pack = new Pack("North");
        Lycanthrope oldMale = createLycanthrope("Old male", Sexe.HOMME, 30, 80);
        Lycanthrope newMale = createLycanthrope("New male", Sexe.HOMME, 30, 60);
        Lycanthrope oldFemale = createLycanthrope("Old female", Sexe.FEMME, 30, 70);
        Lycanthrope highestLevelFemale = createLycanthrope("Highest level", Sexe.FEMME, 30, 60);
        pack.add(oldMale);
        pack.add(newMale);
        pack.add(oldFemale);
        pack.add(highestLevelFemale);
        pack.assignRank(oldMale, Rank.ALPHA);
        pack.assignRank(highestLevelFemale, Rank.OMEGA);
        AlphaCouple oldCouple = AlphaCouple.form(oldMale);
        highestLevelFemale.setStrength(100);
        pack.assignRank(newMale, Rank.ALPHA);

        AlphaCouple newCouple = AlphaCouple.form(newMale);

        assertSame(newMale, newCouple.getMale());
        assertSame(highestLevelFemale, newCouple.getFemale());
        assertEquals(Rank.ALPHA, highestLevelFemale.getRank());
        assertEquals(Rank.BETA, oldMale.getRank());
        assertEquals(Rank.BETA, oldFemale.getRank());
    }

    @Test
    void failedReconstitutionDoesNotDemoteTheCurrentAlphaCouple() {
        Pack pack = new Pack("North");
        Lycanthrope oldMale = createLycanthrope("Old male", Sexe.HOMME, 30, 80);
        Lycanthrope newMale = createLycanthrope("New male", Sexe.HOMME, 30, 60);
        Lycanthrope onlyFemale = createLycanthrope("Only female", Sexe.FEMME, 30, 70);
        pack.add(oldMale);
        pack.add(newMale);
        pack.add(onlyFemale);
        pack.assignRank(oldMale, Rank.ALPHA);
        AlphaCouple oldCouple = AlphaCouple.form(oldMale);
        onlyFemale.mourir();
        pack.assignRank(newMale, Rank.ALPHA);

        assertThrows(IllegalStateException.class, () -> AlphaCouple.form(newMale));

        assertSame(oldCouple, pack.getAlphaCouple());
        assertEquals(Rank.ALPHA, oldMale.getRank());
        assertEquals(Rank.ALPHA, onlyFemale.getRank());
    }

    @Test
    void reproductionCreatesOneToSevenYoungWithTheAvailableRank() {
        Pack pack = new Pack("North");
        Lycanthrope male = createLycanthrope("Male", Sexe.HOMME, 30, 80);
        Lycanthrope female = createLycanthrope("Female", Sexe.FEMME, 30, 70);
        pack.add(male);
        pack.add(female);
        pack.assignRank(male, Rank.ALPHA);
        AlphaCouple couple = AlphaCouple.form(male);

        List<Lycanthrope> litter = couple.reproduce();

        assertTrue(litter.size() >= 1 && litter.size() <= 7);
        assertTrue(litter.stream().allMatch(young -> young.getAge() == 0 && young.getRank() == Rank.BETA));
        assertTrue(litter.stream().allMatch(young -> young.getPack() == pack));
    }

    @Test
    void newbornsAreGammaWhenThePackAlreadyHasGammas() {
        Pack pack = new Pack("North");
        Lycanthrope male = createLycanthrope("Male", Sexe.HOMME, 30, 80);
        Lycanthrope female = createLycanthrope("Female", Sexe.FEMME, 30, 70);
        Lycanthrope gamma = createLycanthrope("Gamma", Sexe.FEMME, 30, 40);
        pack.add(male);
        pack.add(female);
        pack.add(gamma);
        pack.assignRank(male, Rank.ALPHA);
        pack.assignRank(gamma, Rank.GAMMA);
        AlphaCouple couple = AlphaCouple.form(male);

        List<Lycanthrope> litter = couple.reproduce();

        assertTrue(litter.stream().allMatch(young -> young.getRank() == Rank.GAMMA));
    }

}