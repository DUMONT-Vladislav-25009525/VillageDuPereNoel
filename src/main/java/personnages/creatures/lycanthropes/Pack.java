package personnages.creatures.lycanthropes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Pack {
    private final String name;
    private final List<Lycanthrope> members = new ArrayList<>();
    private AlphaCouple alphaCouple;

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
        if (lycanthrope != null && lycanthrope.isEnVie() && isInAlphaCouple(lycanthrope)) {
            throw new IllegalStateException("Cannot remove an alpha couple member without reorganizing the pack");
        }
        if (!members.remove(lycanthrope)) {
            return false;
        }
        if (alphaCouple != null
                && (alphaCouple.getMale() == lycanthrope || alphaCouple.getFemale() == lycanthrope)) {
            alphaCouple = null;
        }
        lycanthrope.setPack(null);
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
            if (member.isEnVie()){
                member.hear(howl);
            } else {
                remove(member);
            }
        }
    }
}
