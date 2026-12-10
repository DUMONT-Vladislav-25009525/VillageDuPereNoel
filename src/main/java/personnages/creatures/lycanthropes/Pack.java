package personnages.creatures.lycanthropes;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import personnages.Sexe;

public class Pack {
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

    void broadcast(Howl howl) {
        for (Lycanthrope member : new ArrayList<>(members)) {
            if (member.isEnVie()) {
                member.hear(howl);
            } else {
                remove(member);
            }
        }
    }
}