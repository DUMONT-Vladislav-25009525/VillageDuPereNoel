package characters.creatures.werewolves;

import org.junit.jupiter.api.Test;
import characters.Gender;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PackHierarchyTest {

    private Werewolf wolf(String name, Gender gender, int age, int strength, double impetuosity) {
        return new Werewolf(name, gender, age, 0, 0, 10, false, strength, impetuosity);
    }

    @Test
    void createHierarchyElectsAlphaCoupleAndRanksByLevel() {
        Pack pack = new Pack("North");
        Werewolf alphaMale = wolf("Fenrir", Gender.MALE, 30, 90, 0.2);
        Werewolf alphaFemale = wolf("Luna", Gender.FEMALE, 28, 85, 0.2);
        Werewolf beta = wolf("Crocs", Gender.MALE, 32, 70, 0.2);
        Werewolf gamma = wolf("Griffe", Gender.FEMALE, 34, 60, 0.2);
        Werewolf omega = wolf("Petit", Gender.MALE, 25, 10, 0.2);

        pack.createHierarchy(List.of(beta, omega, alphaFemale, alphaMale, gamma));

        assertNotNull(pack.getAlphaCouple());
        assertSame(alphaMale, pack.getAlphaCouple().getMale());
        assertSame(alphaFemale, pack.getAlphaCouple().getFemale());
        assertEquals(Rank.ALPHA, alphaMale.getRank());
        assertEquals(Rank.ALPHA, alphaFemale.getRank());
        assertEquals(Rank.BETA, beta.getRank());
        assertEquals(Rank.GAMMA, gamma.getRank());
        assertEquals(Rank.OMEGA, omega.getRank());
    }

    @Test
    void dominationRefusedAgainstAlphaFemaleOrTooStrongTarget() {
        Pack pack = new Pack("North");
        Werewolf alphaMale = wolf("Fenrir", Gender.MALE, 30, 90, 0.0);
        Werewolf alphaFemale = wolf("Luna", Gender.FEMALE, 28, 40, 0.0);
        Werewolf challenger = wolf("Beta", Gender.MALE, 30, 60, 0.0);
        pack.createHierarchy(List.of(alphaMale, alphaFemale, challenger));

        assertFalse(pack.attemptDomination(challenger, alphaFemale));
        assertFalse(pack.attemptDomination(challenger, alphaMale));
    }

    @Test
    void successfulDominationSwapsRanksUpdatesFactorsAndDoesNotKill() {
        Pack pack = new Pack("North");
        Werewolf alphaMale = wolf("Fenrir", Gender.MALE, 30, 90, 0.2);
        Werewolf alphaFemale = wolf("Luna", Gender.FEMALE, 28, 85, 0.2);
        Werewolf higherRank = wolf("Beta", Gender.MALE, 30, 60, 0.2);
        Werewolf challenger = wolf("Gamma", Gender.MALE, 30, 60, 0.5);
        pack.createHierarchy(List.of(alphaMale, alphaFemale, higherRank, challenger));

        pack.assignRank(higherRank, Rank.BETA);
        pack.assignRank(challenger, Rank.GAMMA);
        // Give challenger a higher domination factor so its level is higher
        challenger.registerDominationExercised();
        challenger.registerDominationExercised();
        int beforeAggressor = challenger.getDominationFactor();
        int beforeTarget = higherRank.getDominationFactor();

        assertTrue(pack.attemptDomination(challenger, higherRank));
        assertEquals(Rank.BETA, challenger.getRank());
        assertEquals(Rank.GAMMA, higherRank.getRank());
        assertEquals(beforeAggressor + 1, challenger.getDominationFactor());
        assertEquals(beforeTarget - 1, higherRank.getDominationFactor());
        assertTrue(challenger.isAlive());
        assertTrue(higherRank.isAlive());
    }

    @Test
    void failedDominationTriggersAggressionLowersAggressorFactorAndDoesNotKill() {
        Pack pack = new Pack("North");
        Werewolf alphaMale = wolf("Fenrir", Gender.MALE, 30, 90, 0.2);
        Werewolf alphaFemale = wolf("Luna", Gender.FEMALE, 28, 85, 0.2);
        Werewolf target = wolf("Beta", Gender.MALE, 30, 75, 0.2);
        Werewolf aggressor = wolf("Gamma", Gender.MALE, 30, 65, 0.5);
        pack.createHierarchy(List.of(alphaMale, alphaFemale, target, aggressor));

        int beforeFactor = aggressor.getDominationFactor();
        assertFalse(pack.attemptDomination(aggressor, target));
        assertEquals(beforeFactor - 1, aggressor.getDominationFactor());
        assertEquals(HowlType.AGGRESSION, aggressor.getLastHeardHowl().getType());
        assertTrue(aggressor.isAlive());
        assertTrue(target.isAlive());
    }

    @Test
    void dominatingAlphaMaleFormsNewCoupleAndDethronedFemaleTakesExPartnersRank() {
        Pack pack = new Pack("North");
        Werewolf oldAlpha = wolf("Fenrir", Gender.MALE, 30, 70, 0.2);
        Werewolf oldFemale = wolf("OldLuna", Gender.FEMALE, 28, 80, 0.2);
        Werewolf otherFemale = wolf("StrongLuna", Gender.FEMALE, 30, 75, 0.2);
        Werewolf challenger = wolf("Skoll", Gender.MALE, 32, 70, 0.5);
        pack.createHierarchy(List.of(oldAlpha, oldFemale, otherFemale, challenger));

        pack.assignRank(challenger, Rank.GAMMA);
        // Make challenger higher level than oldAlpha and otherFemale higher level than oldFemale
        for (int i = 0; i < 6; i++) {
            challenger.registerDominationExercised();
            otherFemale.registerDominationExercised();
        }

        assertTrue(pack.attemptDomination(challenger, oldAlpha));

        assertSame(challenger, pack.getAlphaCouple().getMale());
        assertSame(otherFemale, pack.getAlphaCouple().getFemale());
        assertEquals(Rank.ALPHA, challenger.getRank());
        assertEquals(Rank.ALPHA, otherFemale.getRank());
        assertEquals(Rank.GAMMA, oldAlpha.getRank());
        assertEquals(Rank.GAMMA, oldFemale.getRank());
    }

    @Test
    void decreaseRanksDemotesBelowThresholdExceptLastOfSexAtRank() {
        Pack pack = new Pack("North");
        Werewolf lastBetaMale = wolf("LastBeta", Gender.MALE, 30, 60, 0.2);
        Werewolf firstBetaFemale = wolf("BetaF1", Gender.FEMALE, 30, 60, 0.2);
        Werewolf secondBetaFemale = wolf("BetaF2", Gender.FEMALE, 30, 60, 0.2);
        pack.add(lastBetaMale);
        pack.add(firstBetaFemale);
        pack.add(secondBetaFemale);
        pack.assignRank(lastBetaMale, Rank.BETA);
        pack.assignRank(firstBetaFemale, Rank.BETA);
        pack.assignRank(secondBetaFemale, Rank.BETA);

        for (int i = 0; i < 3; i++) {
            lastBetaMale.registerDominationSuffered();
            firstBetaFemale.registerDominationSuffered();
        }

        pack.decreaseRanks();

        assertEquals(Rank.BETA, lastBetaMale.getRank());
        assertEquals(Rank.GAMMA, firstBetaFemale.getRank());
        assertEquals(Rank.BETA, secondBetaFemale.getRank());
    }

    @Test
    void declareOmegasMarksWeakAdultsAsOmega() {
        Pack pack = new Pack("North");
        Werewolf strong = wolf("Fenrir", Gender.MALE, 30, 90, 0.2);
        Werewolf female = wolf("Luna", Gender.FEMALE, 28, 90, 0.2);
        Werewolf weakAdult = wolf("Weak", Gender.MALE, 25, 20, 0.2);
        Werewolf young = wolf("Pup", Gender.MALE, 5, 10, 0.2);

        pack.add(strong);
        pack.add(female);
        pack.add(weakAdult);
        pack.add(young);
        pack.assignRank(strong, Rank.ALPHA);
        AlphaCouple.form(pack);
        pack.assignRank(weakAdult, Rank.GAMMA);
        pack.assignRank(young, Rank.DELTA);

        pack.declareOmegas();

        assertEquals(Rank.OMEGA, weakAdult.getRank());
        assertEquals(Rank.DELTA, young.getRank());
    }

    @Test
    void higherRankedDominatingOmegaKeepsHigherRankAndNonAdultCannotChallengeAlpha() {
        Pack pack = new Pack("North");
        Werewolf alphaMale = wolf("Fenrir", Gender.MALE, 30, 90, 0.2);
        Werewolf alphaFemale = wolf("Luna", Gender.FEMALE, 28, 85, 0.2);
        Werewolf beta = wolf("Beta", Gender.MALE, 30, 75, 0.2);
        Werewolf omega = wolf("Omega", Gender.MALE, 25, 10, 0.2);
        Werewolf young = wolf("Pup", Gender.MALE, 5, 60, 1.0);

        pack.createHierarchy(List.of(alphaMale, alphaFemale, beta, omega, young));
        assertEquals(Rank.BETA, beta.getRank());
        assertEquals(Rank.OMEGA, omega.getRank());

        assertTrue(pack.attemptDomination(beta, omega));
        assertEquals(Rank.BETA, beta.getRank());
        assertEquals(Rank.OMEGA, omega.getRank());

        assertFalse(pack.attemptDomination(alphaFemale, alphaMale));
        assertFalse(pack.attemptDomination(young, alphaMale));
    }
}
