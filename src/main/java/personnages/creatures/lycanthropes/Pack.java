package personnages.creatures.lycanthropes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Pack {
    private final String name;
    private final List<Lycanthrope> members = new ArrayList<>();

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

    public boolean remove(Lycanthrope lycanthrope) {
        if (!members.remove(lycanthrope)) {
            return false;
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
