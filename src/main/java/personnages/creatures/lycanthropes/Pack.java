package personnages.creatures.lycanthropes;

import personnages.Sexe;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Pack {
    private final String name;
    private final List<Lycanthrope> members = new ArrayList<>();
    private Lycanthrope alphaMale;
    private Lycanthrope alphaFemale;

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

    public boolean add(Lycanthrope lycanthrope) {
        if (lycanthrope == null) {
            throw new IllegalArgumentException("Lycanthrope cannot be null");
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

    public Lycanthrope getAlphaMale() {
        return alphaMale;
    }

    public Lycanthrope getAlphaFemale() {
        return alphaFemale;
    }

    public boolean hasAlphaCouple() {
        return alphaMale != null && alphaFemale != null;
    }

    public boolean isInAlphaCouple(Lycanthrope lycanthrope) {
        return lycanthrope != null && (lycanthrope == alphaMale || lycanthrope == alphaFemale);
    }

    /**
     * Sets the pack's alpha couple from two living adult pack members of opposite sexes.
     */
    public void setAlphaCouple(Lycanthrope male, Lycanthrope female) {
        if (male == null || female == null) {
            throw new IllegalArgumentException("Alpha couple members cannot be null");
        }
        if (!members.contains(male) || !members.contains(female)) {
            throw new IllegalStateException("Alpha couple members must belong to the pack");
        }
        if (male.getSexe() != Sexe.HOMME || female.getSexe() != Sexe.FEMME) {
            throw new IllegalArgumentException("Alpha couple requires one male and one female");
        }
        if (male.getAgeCategory() != AgeCategory.ADULT || female.getAgeCategory() != AgeCategory.ADULT) {
            throw new IllegalArgumentException("Alpha couple members must be adults");
        }
        if (!male.isEnVie() || !female.isEnVie()) {
            throw new IllegalArgumentException("Alpha couple members must be alive");
        }
        if (this.alphaMale != null && this.alphaMale != male && this.alphaMale.getRank() == Rank.ALPHA) {
            this.alphaMale.setRank(Rank.BETA);
        }
        if (this.alphaFemale != null && this.alphaFemale != female && this.alphaFemale.getRank() == Rank.ALPHA) {
            this.alphaFemale.setRank(Rank.BETA);
        }
        this.alphaMale = male;
        this.alphaFemale = female;
        male.setRank(Rank.ALPHA);
        female.setRank(Rank.ALPHA);
    }

    /**
     * Clears the current alpha couple reference so members can be reorganized or removed.
     */
    public void clearAlphaCouple() {
        this.alphaMale = null;
        this.alphaFemale = null;
    }

    public boolean remove(Lycanthrope lycanthrope) {
        if (lycanthrope != null && lycanthrope.isEnVie() && isInAlphaCouple(lycanthrope)) {
            throw new IllegalStateException("Cannot remove an alpha couple member without reorganizing the pack");
        }
        if (!members.remove(lycanthrope)) {
            return false;
        }
        if (lycanthrope == alphaMale) {
            alphaMale = null;
        } else if (lycanthrope == alphaFemale) {
            alphaFemale = null;
        }
        lycanthrope.setPack(null);
        return true;
    }

    public String afficherCaracteristiques() {
        StringBuilder sb = new StringBuilder();
        sb.append("Meute '").append(name).append("' (").append(members.size()).append(" membre(s))\n");
        if (hasAlphaCouple()) {
            sb.append("  Couple alpha : ").append(alphaMale.getNom())
                    .append(" & ").append(alphaFemale.getNom()).append('\n');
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
            if (member.isEnVie()){
                member.hear(howl);
            } else {
                remove(member);
            }
        }
    }
}
