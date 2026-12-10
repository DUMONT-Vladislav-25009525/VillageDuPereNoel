package personnages.creatures.lycanthropes;

import personnages.Sexe;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import personnages.Sexe;

public class Pack {
    public static final int DOMINATION_LOSS_THRESHOLD = -2;
    public static final double OMEGA_STRENGTH_RATIO = 0.6;

    private final String name;
    private final List<Lycanthrope> members = new ArrayList<>();
    private AlphaCouple alphaCouple;
    private boolean dissolved;

    public Pack(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Pack name cannot be blank");
        }
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public List<Lycanthrope> getMembers() {
        return Collections.unmodifiableList(members);
    }

    public AlphaCouple getAlphaCouple() {
        return alphaCouple;
    }

    void setAlphaCouple(AlphaCouple alphaCouple) {
        this.alphaCouple = alphaCouple;
    }

    public boolean isDissolved() {
        return dissolved;
    }

    public boolean hasBothSexesAlive() {
        boolean hasMale = false;
        boolean hasFemale = false;
        for (Lycanthrope member : members) {
            if (!member.isEnVie()) {
                continue;
            }
            if (member.getSexe() == Sexe.HOMME && member.getAgeCategory() == AgeCategory.ADULT) {
                hasMale = true;
            } else if (member.getSexe() == Sexe.FEMME && member.getAgeCategory() == AgeCategory.ADULT) {
                hasFemale = true;
            }
            if (hasMale && hasFemale) {
                return true;
            }
        }
        return false;
    }

    public void dissolve() {
        if (dissolved) {
            return;
        }
        dissolved = true;
        alphaCouple = null;
        List<Lycanthrope> remaining = new ArrayList<>(members);
        members.clear();
        for (Lycanthrope member : remaining) {
            member.setPack(null);
        }
    }

    public boolean add(Lycanthrope lycanthrope) {
        if (lycanthrope == null) {
            throw new IllegalArgumentException("Lycanthrope cannot be null");
        }
        if (dissolved) {
            throw new IllegalStateException("Cannot add members to a dissolved pack");
        }
        if (lycanthrope.getPack() == this) {
            return false;
        }
        lycanthrope.leavePack();
        members.add(lycanthrope);
        lycanthrope.setPack(this);
        return true;
    }

    public void assignRank(Lycanthrope lycanthrope, Rank rank) {
        if (lycanthrope == null || rank == null) {
            throw new IllegalArgumentException("Lycanthrope and rank cannot be null");
        }
        if (!members.contains(lycanthrope)) {
            throw new IllegalStateException("Only a pack member can be assigned a rank");
        }
        lycanthrope.setRank(rank);
    }

    public boolean isInAlphaCouple(Lycanthrope lycanthrope) {
        return alphaCouple != null && lycanthrope != null
                && (alphaCouple.getMale() == lycanthrope || alphaCouple.getFemale() == lycanthrope);
    }

    /**
     * Clears the current alpha couple reference so members can be reorganized or removed.
     */
    public void clearAlphaCouple() {
        this.alphaCouple = null;
    }

    public boolean remove(Lycanthrope lycanthrope) {
        if (!members.remove(lycanthrope)) {
            return false;
        }

        AlphaCouple previousCouple = this.alphaCouple;
        boolean wasMale = previousCouple != null && previousCouple.getMale() == lycanthrope;
        boolean wasFemale = previousCouple != null && previousCouple.getFemale() == lycanthrope;

        lycanthrope.setPack(null);

        if (!hasBothSexesAlive() && previousCouple != null) {
            dissolve();
            return true;
        }

        if (wasMale || wasFemale) {
            this.alphaCouple = null;
            if (previousCouple != null) {
                try {
                    if (wasMale) {
                        previousCouple.reformAfterMaleLeft();
                    } else {
                        previousCouple.reformAfterFemaleLeft();
                    }
                } catch (IllegalStateException e) {
                    dissolve();
                }
            }
        }
        return true;
    }

    public String afficherCaracteristiques() {
        StringBuilder sb = new StringBuilder();
        sb.append("Meute '").append(name).append("' (").append(members.size()).append(" membre(s))\n");
        if (alphaCouple != null) {
            sb.append("  Couple alpha : ").append(alphaCouple.getMale().getNom())
                    .append(" & ").append(alphaCouple.getFemale().getNom()).append('\n');
        } else {
            sb.append("  Couple alpha : non défini\n");
        }
        for (Lycanthrope member : members) {
            sb.append("  - ").append(member.getNom())
                    .append(" [").append(member.getSexe())
                    .append(", ").append(member.getAgeCategory())
                    .append(", rang=").append(member.getRank())
                    .append(", force=").append(member.getStrength())
                    .append(", niveau=").append(member.computeLevel())
                    .append(", domination=").append(member.getDominationFactor())
                    .append("]\n");
        }
        return sb.toString();
    }

    public void afficher() {
        System.out.print(afficherCaracteristiques());
    }

    void broadcast(Howl howl) {
        for (Lycanthrope member : new ArrayList<>(members)) {
            if (member.isEnVie()) {
                member.hear(howl);
            } else {
                remove(member);
            }
        }
    }

    /**
     * Builds the initial pack hierarchy from a collection of lycanthropes,
     * electing the alpha couple and ranking remaining members by level.
     */
    public void createHierarchy(Collection<Lycanthrope> lycanthropes) {
        if (lycanthropes == null) {
            throw new IllegalArgumentException("Lycanthropes collection cannot be null");
        }
        for (Lycanthrope l : lycanthropes) {
            if (l != null && l.isEnVie()) {
                add(l);
            }
        }

        Lycanthrope strongestMale = findStrongestAdult(Sexe.HOMME);
        Lycanthrope strongestFemale = findStrongestAdult(Sexe.FEMME);

        if (strongestMale != null) {
            assignRank(strongestMale, Rank.ALPHA);
            if (strongestFemale != null) {
                AlphaCouple.form(this);
            }
        }

        List<Lycanthrope> remaining = new ArrayList<>();
        for (Lycanthrope member : members) {
            if (member.isEnVie() && member != strongestMale
                    && (alphaCouple == null || member != alphaCouple.getFemale())) {
                remaining.add(member);
            }
        }
        remaining.sort(Comparator.comparingInt(Lycanthrope::computeLevel)
                .thenComparingInt(Lycanthrope::getStrength)
                .reversed());

        Rank currentRank = Rank.BETA;
        for (Lycanthrope member : remaining) {
            assignRank(member, currentRank);
            if (currentRank != Rank.PSI && currentRank != Rank.OMEGA) {
                currentRank = currentRank.getLowerRank();
            }
        }
        declareOmegas();
    }

    /**
     * Forms a new alpha couple led by the given male, dethroning the previous couple
     * and giving the dethroned female her former partner's rank.
     */
    public AlphaCouple formAlphaCouple(Lycanthrope alphaMale) {
        if (alphaMale == null || !members.contains(alphaMale)) {
            throw new IllegalArgumentException("Alpha male must belong to the pack");
        }
        AlphaCouple previous = this.alphaCouple;
        Rank dethronedRank = Rank.BETA;
        if (previous != null && previous.getMale() != alphaMale
                && previous.getMale().getRank() != null
                && previous.getMale().getRank() != Rank.ALPHA) {
            dethronedRank = previous.getMale().getRank();
        }

        Rank previousAggressorRank = alphaMale.getRank();
        assignRank(alphaMale, Rank.ALPHA);
        AlphaCouple formed;
        try {
            formed = AlphaCouple.form(alphaMale);
        } catch (RuntimeException e) {
            if (previousAggressorRank != null && previousAggressorRank != Rank.ALPHA) {
                assignRank(alphaMale, previousAggressorRank);
            }
            throw e;
        }

        if (previous != null && previous != formed) {
            if (previous.getMale() != formed.getMale()) {
                assignRank(previous.getMale(), dethronedRank);
            }
            if (previous.getFemale() != formed.getFemale()) {
                assignRank(previous.getFemale(), dethronedRank);
            }
        }
        return formed;
    }

    /**
     * Attempts a domination from aggressor onto target following pack rules.
     *
     * @return true if the domination succeeded, false otherwise.
     */
    public boolean attemptDomination(Lycanthrope aggressor, Lycanthrope target) {
        if (aggressor == null || target == null) {
            throw new IllegalArgumentException("Aggressor and target cannot be null");
        }
        if (!members.contains(aggressor) || !members.contains(target)) {
            throw new IllegalStateException("Both lycanthropes must belong to this pack");
        }
        if (!aggressor.isEnVie() || !target.isEnVie() || aggressor == target) {
            return false;
        }
        if (alphaCouple != null && alphaCouple.getFemale() == target) {
            return false;
        }
        if (alphaCouple != null && alphaCouple.getMale() == target
                && (aggressor.getSexe() != Sexe.HOMME || aggressor.getAgeCategory() != AgeCategory.ADULT)) {
            return false;
        }
        double perceivedStrength = aggressor.getStrength() * (1.0 + aggressor.getImpetuosityFactor());
        if (target.getStrength() > perceivedStrength) {
            return false;
        }

        aggressor.howl(HowlType.DOMINATION);

        if (aggressor.computeLevel() > target.computeLevel() || target.getRank() == Rank.OMEGA) {
            aggressor.registerDominationExercised();
            target.registerDominationSuffered();

            Rank aggressorRank = aggressor.getRank();
            Rank targetRank = target.getRank();
            if (aggressorRank != null && targetRank != null && aggressorRank.isLowerThan(targetRank)) {
                assignRank(aggressor, targetRank);
                assignRank(target, aggressorRank);
            }

            if (alphaCouple != null && alphaCouple.getMale() == target
                    && aggressor.getSexe() == Sexe.HOMME
                    && aggressor.getAgeCategory() == AgeCategory.ADULT) {
                formAlphaCouple(aggressor);
            }
            return true;
        } else {
            aggressor.registerDominationSuffered();
            target.howl(HowlType.AGGRESSION);
            return false;
        }
    }

    /**
     * Demotes members whose domination factor falls below the threshold,
     * unless they are the last living member of their sex at that rank.
     */
    public void decreaseRanks() {
        for (Lycanthrope member : new ArrayList<>(members)) {
            if (!member.isEnVie() || member.getRank() == null || member.getRank() == Rank.OMEGA) {
                continue;
            }
            if (alphaCouple != null
                    && (alphaCouple.getMale() == member || alphaCouple.getFemale() == member)) {
                continue;
            }
            if (member.getDominationFactor() < DOMINATION_LOSS_THRESHOLD
                    && countBySexAndRank(member.getSexe(), member.getRank()) > 1) {
                assignRank(member, member.getRank().getLowerRank());
            }
        }
    }

    /**
     * Marks living adult non-alpha members whose strength is below the group average threshold as OMEGA.
     */
    public void declareOmegas() {
        double sum = 0.0;
        int count = 0;
        for (Lycanthrope member : members) {
            if (member.isEnVie()) {
                sum += member.getStrength();
                count++;
            }
        }
        if (count == 0) {
            return;
        }
        double threshold = (sum / count) * OMEGA_STRENGTH_RATIO;
        for (Lycanthrope member : members) {
            if (!member.isEnVie() || member.getAgeCategory() != AgeCategory.ADULT) {
                continue;
            }
            if (alphaCouple != null
                    && (alphaCouple.getMale() == member || alphaCouple.getFemale() == member)) {
                continue;
            }
            if (member.getStrength() < threshold) {
                assignRank(member, Rank.OMEGA);
            }
        }
    }

    private Lycanthrope findStrongestAdult(Sexe sexe) {
        Lycanthrope best = null;
        for (Lycanthrope member : members) {
            if (member.isEnVie() && member.getSexe() == sexe && member.getAgeCategory() == AgeCategory.ADULT) {
                if (best == null || member.getStrength() > best.getStrength()) {
                    best = member;
                }
            }
        }
        return best;
    }

    private int countBySexAndRank(Sexe sexe, Rank rank) {
        int count = 0;
        for (Lycanthrope member : members) {
            if (member.isEnVie() && member.getSexe() == sexe && member.getRank() == rank) {
                count++;
            }
        }
        return count;
    }
}
