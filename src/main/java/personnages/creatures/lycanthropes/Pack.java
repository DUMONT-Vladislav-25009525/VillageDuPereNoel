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

    public boolean remove(Lycanthrope lycanthrope) {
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
