package buildings.types;

import buildings.Activity;
import buildings.Building;
import buildings.rules.AdmissionRule;
import buildings.rules.CreatureRule;
import buildings.rules.AndRule;
import buildings.rules.SameSpeciesRule;
import characters.Npc;
import characters.creatures.werewolves.Werewolf;
import characters.creatures.werewolves.Pack;
import characters.creatures.werewolves.Rank;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/** Represents Enclosure in the Santa's Village simulation. */
public class Enclosure extends Building {

    private static final double SUPERFICIE = 120.0;
    private static final int CAPACITE = 15;
    private static final Set<Pack> ATTACHED_PACKS = Collections.newSetFromMap(new WeakHashMap<>());

    private Pack pack;

    /** Creates a new Enclosure instance. */
    public Enclosure() {
        this(false);
    }

    /** Creates a new Enclosure instance. */
    public Enclosure(boolean open) {
        super(SUPERFICIE, CAPACITE, List.of(Activity.REST),
                List.of(createAdmissionRule()), open);
    }

    private static AdmissionRule createAdmissionRule() {
        AdmissionRule baseRule = new AndRule(new CreatureRule(), new SameSpeciesRule());
        return (batiment, personnage) -> {
            if (!baseRule.allows(batiment, personnage)) {
                return false;
            }
            if (batiment instanceof Enclosure enclos) {
                return enclos.allowsPackAdmission(personnage);
            }
            return true;
        };
    }

    private boolean allowsPackAdmission(Npc personnage) {
        if (pack == null) {
            return true;
        }
        if (!(personnage instanceof Werewolf lycanthrope)) {
            return false;
        }
        Pack candidatePack = lycanthrope.getPack();
        return candidatePack == null || candidatePack == pack;
    }

    /** Executes getPack. */
    public Pack getPack() {
        detachIfDissolved();
        return pack;
    }

    private void detachIfDissolved() {
        if (this.pack != null && this.pack.isDissolved()) {
            ATTACHED_PACKS.remove(this.pack);
            this.pack = null;
        }
    }

    /**
     * Attaches at most one pack to this enclosure and synchronizes current lycanthropes.
     *
     * @return false if another pack is already attached or incompatible occupants are present.
     */
    public boolean attachPack(Pack newPack) {
        if (newPack == null) {
            throw new IllegalArgumentException("Pack cannot be null");
        }
        if (this.pack != null || ATTACHED_PACKS.contains(newPack)) {
            return false;
        }
        for (Werewolf member : newPack.getMembers()) {
            if (member.getLocation() != null && member.getLocation() != this) {
                return false;
            }
        }
        for (Npc p : getCharacters()) {
            if (!(p instanceof Werewolf l)) {
                return false;
            }
            if (l.getPack() != null && l.getPack() != newPack) {
                return false;
            }
        }
        this.pack = newPack;
        ATTACHED_PACKS.add(newPack);
        for (Npc p : getCharacters()) {
            if (p instanceof Werewolf l && l.getPack() != newPack) {
                newPack.add(l);
            }
        }
        return true;
    }

    private boolean hasMemberInOtherBuilding(Pack candidatePack) {
        for (Werewolf member : candidatePack.getMembers()) {
            if (member.getLocation() != null && member.getLocation() != this) {
                return true;
            }
        }
        return false;
    }

    @Override
    /** Executes degrade. */
    protected void degrade() {
        super.degrade();
        detachIfDissolved();
        if (this.pack == null) {
            for (Npc p : getCharacters()) {
                if (p instanceof Werewolf l && l.isAlive() && l.getPack() != null
                        && !ATTACHED_PACKS.contains(l.getPack())
                        && !hasMemberInOtherBuilding(l.getPack())) {
                    this.pack = l.getPack();
                    ATTACHED_PACKS.add(this.pack);
                    break;
                }
            }
        }
        if (this.pack != null) {
            for (Npc p : getCharacters()) {
                if (p instanceof Werewolf l && l.isAlive() && l.getPack() != this.pack) {
                    this.pack.add(l);
                }
            }
        }
    }

    @Override
    /** Executes leave. */
    public boolean leave(Npc p) {
        detachIfDissolved();
        if (p instanceof Werewolf l && pack != null && pack.getMembers().contains(l)) {
            if (l.isAlive() && pack.isInAlphaCouple(l)) {
                throw new IllegalStateException("Cannot remove an alpha couple member without reorganizing the pack");
            }
            pack.remove(l);
        }
        return super.leave(p);
    }

    @Override
    /** Executes transfer. */
    public boolean transfer(Npc p, Building destination) {
        boolean removedFromPack = false;
        Rank previousRank = null;
        if (p instanceof Werewolf l && pack != null && pack.getMembers().contains(l)) {
            if (l.isAlive() && pack.isInAlphaCouple(l)) {
                throw new IllegalStateException("Cannot transfer an alpha couple member without reorganizing the pack");
            }
            previousRank = l.getRank();
            removedFromPack = pack.remove(l);
        }
        boolean transferred = super.transfer(p, destination);
        if (!transferred && removedFromPack && p instanceof Werewolf l && pack != null) {
            pack.add(l);
            if (previousRank != null) {
                pack.assignRank(l, previousRank);
            }
        }
        return transferred;
    }

    @Override
    /** Executes displayCharacteristics. */
    public String displayCharacteristics() {
        StringBuilder sb = new StringBuilder(super.displayCharacteristics());
        if (pack != null) {
            sb.append(pack.displayCharacteristics());
        } else {
            sb.append("  Meute : aucune\n");
        }
        return sb.toString();
    }
}
