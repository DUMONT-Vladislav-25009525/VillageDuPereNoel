package personnages.creatures.lycanthropes;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;
import personnages.Sexe;

public class AlphaCouple extends Couple {
    private static final List<String> OFFSPRING_NAMES = List.of(
            "Aurore", "Boreal", "Eira", "Fenrir", "Flocon", "Freki", "Givre",
            "Hati", "Luna", "Nox", "Orion", "Runa", "Skoll", "Ulf", "Ylva");
    private static final List<String> OFFSPRING_NAMES_SUFFIXES = List.of(
            "Nevot", "Martin", "Mickaël", "Snow", "Cold", "Moon", "Raclette", "Cheese", "Fondue");

    public AlphaCouple(Lycanthrope male, Lycanthrope female) {
        this(male, female, true);
    }

    private AlphaCouple(Lycanthrope male, Lycanthrope female, boolean validateStrengthOrder) {
        super(male, female);
        Pack pack = male.getPack();
        if (male.getSexe() != Sexe.HOMME || female.getSexe() != Sexe.FEMME) {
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
                && (strongestAdultByStrength(pack, Sexe.HOMME) != male
                || strongestAdultByStrength(pack, Sexe.FEMME) != female)) {
            throw new IllegalArgumentException("The initial couple must bring together the strongest adults of each sex");
        }
        if (validateStrengthOrder && pack.getAlphaCouple() != null) {
            throw new IllegalStateException("Use form(male) to replace the current alpha couple");
        }
        pack.assignRank(female, Rank.ALPHA);
        pack.setAlphaCouple(this);
    }

    public static AlphaCouple form(Pack pack) {
        Objects.requireNonNull(pack, "Pack cannot be null");
        if (pack.isDissolved() || !pack.hasBothSexesAlive()) {
            throw new IllegalStateException("Pack is dissolved or lacks at least one living male and female");
        }
        return form(strongestAdultByStrength(pack, Sexe.HOMME));
    }

    public static AlphaCouple form(Lycanthrope male) {
        Objects.requireNonNull(male, "Alpha male cannot be null");
        Pack pack = male.getPack();
        if (pack == null || pack.isDissolved() || !pack.getMembers().contains(male)) {
            throw new IllegalArgumentException("Alpha male must belong to an active pack");
        }
        if (!pack.hasBothSexesAlive()) {
            pack.dissolve();
            throw new IllegalStateException("Pack dissolved: at least one living male and female are required");
        }
        if (male.getSexe() != Sexe.HOMME || !isAdultAndAlive(male) || male.getRank() != Rank.ALPHA) {
            throw new IllegalArgumentException("Male must be a living adult with ALPHA rank");
        }

        AlphaCouple previous = pack.getAlphaCouple();
        if (previous != null && previous.getMale() == male) {
            return previous;
        }

        Lycanthrope female;
        if (previous == null) {
            if (strongestAdultByStrength(pack, Sexe.HOMME) != male) {
                throw new IllegalArgumentException("The initial alpha male must be the strongest adult male");
            }
            female = strongestAdultByStrength(pack, Sexe.FEMME);
        } else {
            if (strongestAdultByLevel(pack, Sexe.FEMME) == null) {
                throw new IllegalStateException("A living adult female is required to form a new alpha couple");
            }
            pack.assignRank(previous.getMale(), Rank.BETA);
            pack.assignRank(previous.getFemale(), Rank.BETA);
            female = strongestAdultByLevel(pack, Sexe.FEMME);
        }
        return new AlphaCouple(male, female, false);
    }

    public AlphaCouple reconstituteAfterDominance(Lycanthrope newAlpha) {
        Objects.requireNonNull(newAlpha, "New alpha male cannot be null");
        if (getMale().getPack() == null || getMale().getPack().getAlphaCouple() != this) {
            throw new IllegalStateException("This is no longer the pack's alpha couple");
        }
        return form(newAlpha);
    }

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

        Lycanthrope currentMale = getMale();
        if (currentMale != null && isAdultAndAlive(currentMale) && pack.getMembers().contains(currentMale)) {
            throw new IllegalStateException("Current alpha male has not left the pack or is still alive");
        }

        Lycanthrope newMale = strongestAdultByStrength(pack, Sexe.HOMME);
        pack.setAlphaCouple(null);
        pack.assignRank(newMale, Rank.ALPHA);

        if (getFemale() != null && pack.getMembers().contains(getFemale()))
            getFemale().setRank(Rank.BETA);
        Lycanthrope newFemale = strongestAdultByStrength(pack, Sexe.FEMME);
        return new AlphaCouple(newMale, newFemale, true);
    }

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

        Lycanthrope male = getMale();
        if (male == null || !isAdultAndAlive(male) || !pack.getMembers().contains(male) || male.getRank() != Rank.ALPHA) {
            throw new IllegalStateException("A living adult ALPHA male is required to reform the couple");
        }

        Lycanthrope formerFemale = getFemale();
        if (formerFemale != null && isAdultAndAlive(formerFemale) && pack.getMembers().contains(formerFemale)) {
            throw new IllegalStateException("Current alpha female has not left the pack or is still alive");
        }

        Lycanthrope newFemale = strongestAdultFemaleExcluding(pack, formerFemale);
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

    public Lycanthrope getMale() {
        return getFirstLycanthrope();
    }

    public Lycanthrope getFemale() {
        return getSecondLycanthrope();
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

    private static Lycanthrope strongestAdultByStrength(Pack pack, Sexe sexe) {
        Lycanthrope strongest = null;
        for (Lycanthrope member : pack.getMembers()) {
            if (member.getSexe() == sexe && isAdultAndAlive(member)
                    && (strongest == null || member.getStrength() > strongest.getStrength())) {
                strongest = member;
            }
        }

        if (strongest == null) {
            throw new IllegalStateException("The pack must contain at least one adult and alive member of each sex");
        }
        return strongest;
    }

    private static Lycanthrope strongestAdultFemaleExcluding(Pack pack, Lycanthrope excluded) {
        Lycanthrope strongest = null;
        for (Lycanthrope member : pack.getMembers()) {
            if (member != excluded && member.getSexe() == Sexe.FEMME && isAdultAndAlive(member)
                    && (strongest == null || member.getStrength() > strongest.getStrength())) {
                strongest = member;
            }
        }
        return strongest;
    }

    private static Lycanthrope strongestAdultByLevel(Pack pack, Sexe sexe) {
        Lycanthrope strongest = null;
        for (Lycanthrope member : pack.getMembers()) {
            if (member.getSexe() == sexe && isAdultAndAlive(member)
                    && (strongest == null || member.computeLevel() > strongest.computeLevel())) {
                strongest = member;
            }
        }
        return strongest;
    }

    private static boolean isAdultAndAlive(Lycanthrope lycanthrope) {
        return lycanthrope.isEnVie() && lycanthrope.getAgeCategory() == AgeCategory.ADULT;
    }

    public List<Lycanthrope> reproduce() {
        if (!getMale().isEnVie() || !getFemale().isEnVie()) {
            throw new IllegalStateException("Both alpha couple members must be alive to reproduce");
        }
        Pack pack = getMale().getPack();
        if (pack == null || pack.isDissolved() || pack != getFemale().getPack() || pack.getAlphaCouple() != this) {
            throw new IllegalStateException("Only the pack's current alpha couple can reproduce");
        }
        Rank offspringRank = pack.getMembers().stream()
                .anyMatch(member -> member.isEnVie() && member.getRank() == Rank.BETA)
                ? Rank.GAMMA
                : Rank.BETA;
        int litterSize = ThreadLocalRandom.current().nextInt(1, 8);
        List<Lycanthrope> offspring = new ArrayList<>(litterSize);
        for (int index = 1; index <= litterSize; index++) {
            Sexe sex = ThreadLocalRandom.current().nextBoolean() ? Sexe.HOMME : Sexe.FEMME;
            String name = OFFSPRING_NAMES.get(ThreadLocalRandom.current().nextInt(OFFSPRING_NAMES.size()))
                    + " " + OFFSPRING_NAMES_SUFFIXES.get(ThreadLocalRandom.current().nextInt(OFFSPRING_NAMES_SUFFIXES.size()));
            Lycanthrope young = new Lycanthrope(name, sex, 0, 0, 0, 0, false);
            pack.add(young);
            pack.assignRank(young, offspringRank);
            offspring.add(young);
        }
        return List.copyOf(offspring);
    }
}