package personnages.creatures;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;
import personnages.Sexe;

public class AlphaCouple extends Couple {
    private final Lycanthrope male;
    private final Lycanthrope female;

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
        this.male = male;
        this.female = female;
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
        if (previous != null && previous.male == male) {
            return previous;
        }

        Lycanthrope female;
        if (previous == null) {
            if (strongestAdultByStrength(pack, Sexe.HOMME) != male) {
                throw new IllegalArgumentException("The initial alpha male must be the strongest adult male");
            }
            female = strongestAdultByStrength(pack, Sexe.FEMME);
        } else {
            strongestAdultByLevel(pack, Sexe.FEMME);
            pack.assignRank(previous.male, Rank.BETA);
            pack.assignRank(previous.female, Rank.BETA);
            female = strongestAdultByLevel(pack, Sexe.FEMME);
        }

        return new AlphaCouple(male, female, false);
    }

    public AlphaCouple reconstituteAfterDominance(Lycanthrope newAlpha) {
        Objects.requireNonNull(newAlpha, "New alpha male cannot be null");
        if (male.getPack() == null || male.getPack().getAlphaCouple() != this) {
            throw new IllegalStateException("This is no longer the pack's alpha couple");
        }
        return form(newAlpha);
    }

    public Lycanthrope getMale() {
        return male;
    }

    public Lycanthrope getFemale() {
        return female;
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
        if (!male.isEnVie() || !female.isEnVie()) {
            throw new IllegalStateException("Both alpha couple members must be alive to reproduce");
        }
        Pack pack = male.getPack();
        if (pack == null || pack != female.getPack() || pack.getAlphaCouple() != this) {
            throw new IllegalStateException("Only the pack's current alpha couple can reproduce");
        }

        Rank offspringRank = pack.getMembers().stream()
                .anyMatch(member -> member.isEnVie() && member.getRank() == Rank.GAMMA)
                ? Rank.GAMMA
                : Rank.BETA;
        int litterSize = ThreadLocalRandom.current().nextInt(1, 8);
        List<Lycanthrope> offspring = new ArrayList<>(litterSize);
        for (int index = 1; index <= litterSize; index++) {
            Sexe sex = ThreadLocalRandom.current().nextBoolean() ? Sexe.HOMME : Sexe.FEMME;
            Lycanthrope young = new Lycanthrope("Offspring " + index, sex, 0, 0, 0, 0, false);
            pack.add(young);
            pack.assignRank(young, offspringRank);
            offspring.add(young);
        }
        return List.copyOf(offspring);
    }
}