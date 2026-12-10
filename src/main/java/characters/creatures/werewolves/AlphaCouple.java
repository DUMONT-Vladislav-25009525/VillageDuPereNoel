package characters.creatures.werewolves;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;
import characters.Gender;

/** Represents AlphaCouple in the Santa's Village simulation. */
public class AlphaCouple extends Couple {
    private static final List<String> OFFSPRING_NAMES = List.of(
            "Aurore", "Boreal", "Eira", "Fenrir", "Flocon", "Freki", "Givre",
            "Hati", "Luna", "Nox", "Orion", "Runa", "Skoll", "Ulf", "Ylva");
    private static final List<String> OFFSPRING_NAMES_SUFFIXES = List.of(
            "Nevot", "Martin", "Mickaël", "Snow", "Cold", "Moon", "Raclette", "Cheese", "Fondue");

    /** Creates a new AlphaCouple instance. */
    public AlphaCouple(Werewolf male, Werewolf female) {
        this(male, female, true);
    }

    private AlphaCouple(Werewolf male, Werewolf female, boolean validateStrengthOrder) {
        super(male, female);
        Pack pack = male.getPack();
        if (male.getGender() != Gender.MALE || female.getGender() != Gender.FEMALE) {
            throw new IllegalArgumentException("The alpha couple must include a male and a female");
        }
        if (pack == null || pack.isDissolved() || pack != female.getPack()
                || !pack.getMembers().contains(male) || !pack.getMembers().contains(female)) {
            throw new IllegalArgumentException("The two members of the alpha couple must belong to the same active pack");
        }
        if (!isAdultAndAlive(male) || !isAdultAndAlive(female)) {
            throw new IllegalArgumentException("The members of the alpha couple must be adults and alive");
        }
        if (male.getRank() != Rank.ALPHA) {
            throw new IllegalArgumentException("The male of the alpha couple must have the rank ALPHA");
        }
        if (validateStrengthOrder
                && (strongestAdultByStrength(pack, Gender.MALE) != male
                || strongestAdultByStrength(pack, Gender.FEMALE) != female)) {
            throw new IllegalArgumentException("The initial couple must bring together the strongest adults of each sex");
        }
        if (validateStrengthOrder && pack.getAlphaCouple() != null) {
            throw new IllegalStateException("Use form(male) to replace the current alpha couple");
        }
        pack.assignRank(female, Rank.ALPHA);
        pack.setAlphaCouple(this);
    }

    /** Executes form. */
    public static AlphaCouple form(Pack pack) {
        Objects.requireNonNull(pack, "Pack cannot be null");
        if (pack.isDissolved() || !pack.hasBothSexesAlive()) {
            throw new IllegalStateException("Pack is dissolved or lacks at least one living male and female");
        }
        return form(strongestAdultByStrength(pack, Gender.MALE));
    }

    /** Executes form. */
    public static AlphaCouple form(Werewolf male) {
        Objects.requireNonNull(male, "Alpha male cannot be null");
        Pack pack = male.getPack();
        if (pack == null || pack.isDissolved() || !pack.getMembers().contains(male)) {
            throw new IllegalArgumentException("Alpha male must belong to an active pack");
        }
        if (!pack.hasBothSexesAlive()) {
            throw new IllegalStateException("At least one living adult male and female are required");
        }
        if (male.getGender() != Gender.MALE || !isAdultAndAlive(male) || male.getRank() != Rank.ALPHA) {
            throw new IllegalArgumentException("Male must be a living adult with ALPHA rank");
        }

        AlphaCouple previous = pack.getAlphaCouple();
        if (previous != null && previous.getMale() == male) {
            return previous;
        }

        Werewolf female;
        if (previous == null) {
            if (strongestAdultByStrength(pack, Gender.MALE) != male) {
                throw new IllegalArgumentException("The initial alpha male must be the strongest adult male");
            }
            female = strongestAdultByStrength(pack, Gender.FEMALE);
        } else {
            if (strongestAdultByLevel(pack, Gender.FEMALE) == null) {
                throw new IllegalStateException("A living adult female is required to form a new alpha couple");
            }
            pack.assignRank(previous.getMale(), Rank.BETA);
            pack.assignRank(previous.getFemale(), Rank.BETA);
            female = strongestAdultByLevel(pack, Gender.FEMALE);
        }
        return new AlphaCouple(male, female, false);
    }

    /** Executes reconstituteAfterDominance. */
    public AlphaCouple reconstituteAfterDominance(Werewolf newAlpha) {
        Objects.requireNonNull(newAlpha, "New alpha male cannot be null");
        if (getMale().getPack() == null || getMale().getPack().getAlphaCouple() != this) {
            throw new IllegalStateException("This is no longer the pack's alpha couple");
        }
        return form(newAlpha);
    }

    /** Executes reformAfterMaleLeft. */
    public AlphaCouple reformAfterMaleLeft() {
        Pack pack = resolvePack();
        if (!pack.hasBothSexesAlive()) {
            pack.dissolve();
            return null;
        }
        if (pack.isDissolved()) {
            return null;
        }
        if (pack.getAlphaCouple() != null && pack.getAlphaCouple() != this) {
            throw new IllegalStateException("This is no longer the pack's alpha couple");
        }

        Werewolf currentMale = getMale();
        if (currentMale != null && isAdultAndAlive(currentMale) && pack.getMembers().contains(currentMale)) {
            throw new IllegalStateException("Current alpha male has not left the pack or is still alive");
        }

        Werewolf newMale = strongestAdultByStrength(pack, Gender.MALE);
        pack.setAlphaCouple(null);
        pack.assignRank(newMale, Rank.ALPHA);

        if (getFemale() != null && pack.getMembers().contains(getFemale()))
            pack.assignRank(getFemale(), Rank.BETA);
        Werewolf newFemale = strongestAdultByStrength(pack, Gender.FEMALE);
        return new AlphaCouple(newMale, newFemale, true);
    }

    /** Executes reformAfterFemaleLeft. */
    public AlphaCouple reformAfterFemaleLeft() {
        Pack pack = resolvePack();
        if (!pack.hasBothSexesAlive()) {
            pack.dissolve();
            return null;
        }
        if (pack.isDissolved()) {
            return null;
        }
        if (pack.getAlphaCouple() != null && pack.getAlphaCouple() != this) {
            throw new IllegalStateException("This is no longer the pack's alpha couple");
        }

        Werewolf male = getMale();
        if (male == null || !isAdultAndAlive(male) || !pack.getMembers().contains(male) || male.getRank() != Rank.ALPHA) {
            throw new IllegalStateException("A living adult ALPHA male is required to reform the couple");
        }

        Werewolf formerFemale = getFemale();
        if (formerFemale != null && isAdultAndAlive(formerFemale) && pack.getMembers().contains(formerFemale)) {
            throw new IllegalStateException("Current alpha female has not left the pack or is still alive");
        }

        Werewolf newFemale = strongestAdultFemaleExcluding(pack, formerFemale);
        if (newFemale == null) {
            pack.dissolve();
            return null;
        }

        if (formerFemale != null && pack.getMembers().contains(formerFemale) && formerFemale.getRank() == Rank.ALPHA) {
            pack.assignRank(formerFemale, Rank.BETA);
        }

        pack.setAlphaCouple(null);
        return new AlphaCouple(male, newFemale, false);
    }

    /** Executes getMale. */
    public Werewolf getMale() {
        return getFirstWerewolf();
    }

    /** Executes getFemale. */
    public Werewolf getFemale() {
        return getSecondWerewolf();
    }

    private Pack resolvePack() {
        Pack pack = getMale() != null && getMale().getPack() != null
                ? getMale().getPack()
                : (getFemale() != null ? getFemale().getPack() : null);
        if (pack == null) {
            throw new IllegalStateException("Cannot resolve pack for alpha couple");
        }
        return pack;
    }

    private static Werewolf strongestAdultByStrength(Pack pack, Gender gender) {
        Werewolf strongest = null;
        for (Werewolf member : pack.getMembers()) {
            if (member.getGender() == gender && isAdultAndAlive(member)
                    && (strongest == null || member.getStrength() > strongest.getStrength())) {
                strongest = member;
            }
        }

        if (strongest == null) {
            throw new IllegalStateException("The pack must contain at least one adult and alive member of each sex");
        }
        return strongest;
    }

    private static Werewolf strongestAdultFemaleExcluding(Pack pack, Werewolf excluded) {
        Werewolf strongest = null;
        for (Werewolf member : pack.getMembers()) {
            if (member != excluded && member.getGender() == Gender.FEMALE && isAdultAndAlive(member)
                    && (strongest == null || member.getStrength() > strongest.getStrength())) {
                strongest = member;
            }
        }
        return strongest;
    }

    private static Werewolf strongestAdultByLevel(Pack pack, Gender gender) {
        Werewolf strongest = null;
        for (Werewolf member : pack.getMembers()) {
            if (member.getGender() == gender && isAdultAndAlive(member)
                    && (strongest == null || member.computeLevel() > strongest.computeLevel())) {
                strongest = member;
            }
        }
        return strongest;
    }

    private static boolean isAdultAndAlive(Werewolf lycanthrope) {
        return lycanthrope.isAlive() && lycanthrope.getAgeCategory() == AgeCategory.ADULT;
    }

    /** Executes reproduce. */
    public List<Werewolf> reproduce() {
        if (!getMale().isAlive() || !getFemale().isAlive()) {
            throw new IllegalStateException("Both alpha couple members must be alive to reproduce");
        }
        Pack pack = getMale().getPack();
        if (pack == null || pack.isDissolved() || pack != getFemale().getPack() || pack.getAlphaCouple() != this) {
            throw new IllegalStateException("Only the pack's current alpha couple can reproduce");
        }
        Rank offspringRank = pack.getMembers().stream()
                .anyMatch(member -> member.isAlive() && member.getRank() == Rank.BETA)
                ? Rank.GAMMA
                : Rank.BETA;
        int litterSize = ThreadLocalRandom.current().nextInt(1, 8);
        List<Werewolf> offspring = new ArrayList<>(litterSize);
        for (int index = 1; index <= litterSize; index++) {
            Gender sex = ThreadLocalRandom.current().nextBoolean() ? Gender.MALE : Gender.FEMALE;
            String name = OFFSPRING_NAMES.get(ThreadLocalRandom.current().nextInt(OFFSPRING_NAMES.size()))
                    + " " + OFFSPRING_NAMES_SUFFIXES.get(ThreadLocalRandom.current().nextInt(OFFSPRING_NAMES_SUFFIXES.size()));
            Werewolf young = new Werewolf(name, sex, 0, 0, 0, 0, false);
            pack.add(young);
            pack.assignRank(young, offspringRank);
            offspring.add(young);
        }
        return List.copyOf(offspring);
    }
}
