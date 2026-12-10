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
        if (pack == null || pack != female.getPack()
                || !pack.getMembers().contains(male) || !pack.getMembers().contains(female)) {
            throw new IllegalArgumentException("The two members of the alpha couple must belong to the same pack");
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
        return form(strongestAdultByStrength(pack, Sexe.HOMME));
    }

    public static AlphaCouple form(Lycanthrope male) {
        Objects.requireNonNull(male, "Alpha male cannot be null");
        Pack pack = male.getPack();
        if (pack == null || !pack.getMembers().contains(male)) {
            throw new IllegalArgumentException("Alpha male must belong to a pack");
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

    public Lycanthrope getMale() {
        return getFirstLycanthrope();
    }

    public Lycanthrope getFemale() {
        return getSecondLycanthrope();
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
        if (pack == null || pack != getFemale().getPack() || pack.getAlphaCouple() != this) {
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
            String name = OFFSPRING_NAMES.get(ThreadLocalRandom.current().nextInt(OFFSPRING_NAMES.size())) + " " + OFFSPRING_NAMES_SUFFIXES.get(ThreadLocalRandom.current().nextInt(OFFSPRING_NAMES_SUFFIXES.size()));
            Lycanthrope young = new Lycanthrope(name, sex, 0, 0, 0, 0, false);
            pack.add(young);
            pack.assignRank(young, offspringRank);
            offspring.add(young);
        }
        return List.copyOf(offspring);
    }
}