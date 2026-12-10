package batiments.types;

import batiments.Activite;
import batiments.Batiment;
import batiments.regles.RegleAdmission;
import batiments.regles.RegleCreature;
import batiments.regles.RegleEt;
import batiments.regles.RegleMemeEspece;
import personnages.Personnage;
import personnages.creatures.lycanthropes.Lycanthrope;
import personnages.creatures.lycanthropes.Pack;
import personnages.creatures.lycanthropes.Rank;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

public class Enclos extends Batiment {

    private static final double SUPERFICIE = 120.0;
    private static final int CAPACITE = 15;
    private static final Set<Pack> ATTACHED_PACKS = Collections.newSetFromMap(new WeakHashMap<>());

    private Pack pack;

    public Enclos() {
        this(false);
    }

    public Enclos(boolean ouvert) {
        super(SUPERFICIE, CAPACITE, List.of(Activite.SE_REPOSER),
                List.of(createAdmissionRule()), ouvert);
    }

    private static RegleAdmission createAdmissionRule() {
        RegleAdmission baseRule = new RegleEt(new RegleCreature(), new RegleMemeEspece());
        return (batiment, personnage) -> {
            if (!baseRule.autorise(batiment, personnage)) {
                return false;
            }
            if (batiment instanceof Enclos enclos) {
                return enclos.allowsPackAdmission(personnage);
            }
            return true;
        };
    }

    private boolean allowsPackAdmission(Personnage personnage) {
        if (pack == null) {
            return true;
        }
        if (!(personnage instanceof Lycanthrope lycanthrope)) {
            return false;
        }
        Pack candidatePack = lycanthrope.getPack();
        return candidatePack == null || candidatePack == pack;
    }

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
    public boolean attacherMeute(Pack newPack) {
        if (newPack == null) {
            throw new IllegalArgumentException("Pack cannot be null");
        }
        if (this.pack != null || ATTACHED_PACKS.contains(newPack)) {
            return false;
        }
        for (Lycanthrope member : newPack.getMembers()) {
            if (member.getLocalisation() != null && member.getLocalisation() != this) {
                return false;
            }
        }
        for (Personnage p : getPersonnages()) {
            if (!(p instanceof Lycanthrope l)) {
                return false;
            }
            if (l.getPack() != null && l.getPack() != newPack) {
                return false;
            }
        }
        this.pack = newPack;
        ATTACHED_PACKS.add(newPack);
        for (Personnage p : getPersonnages()) {
            if (p instanceof Lycanthrope l && l.getPack() != newPack) {
                newPack.add(l);
            }
        }
        return true;
    }

    private boolean hasMemberInOtherBuilding(Pack candidatePack) {
        for (Lycanthrope member : candidatePack.getMembers()) {
            if (member.getLocalisation() != null && member.getLocalisation() != this) {
                return true;
            }
        }
        return false;
    }

    @Override
    protected void degradation() {
        super.degradation();
        detachIfDissolved();
        if (this.pack == null) {
            for (Personnage p : getPersonnages()) {
                if (p instanceof Lycanthrope l && l.isEnVie() && l.getPack() != null
                        && !ATTACHED_PACKS.contains(l.getPack())
                        && !hasMemberInOtherBuilding(l.getPack())) {
                    this.pack = l.getPack();
                    ATTACHED_PACKS.add(this.pack);
                    break;
                }
            }
        }
        if (this.pack != null) {
            for (Personnage p : getPersonnages()) {
                if (p instanceof Lycanthrope l && l.isEnVie() && l.getPack() != this.pack) {
                    this.pack.add(l);
                }
            }
        }
    }

    @Override
    public boolean quitter(Personnage p) {
        detachIfDissolved();
        if (p instanceof Lycanthrope l && pack != null && pack.getMembers().contains(l)) {
            if (l.isEnVie() && pack.isInAlphaCouple(l)) {
                throw new IllegalStateException("Cannot remove an alpha couple member without reorganizing the pack");
            }
            pack.remove(l);
        }
        return super.quitter(p);
    }

    @Override
    public boolean transferer(Personnage p, Batiment destination) {
        boolean removedFromPack = false;
        Rank previousRank = null;
        if (p instanceof Lycanthrope l && pack != null && pack.getMembers().contains(l)) {
            if (l.isEnVie() && pack.isInAlphaCouple(l)) {
                throw new IllegalStateException("Cannot transfer an alpha couple member without reorganizing the pack");
            }
            previousRank = l.getRank();
            removedFromPack = pack.remove(l);
        }
        boolean transferred = super.transferer(p, destination);
        if (!transferred && removedFromPack && p instanceof Lycanthrope l && pack != null) {
            pack.add(l);
            if (previousRank != null) {
                pack.assignRank(l, previousRank);
            }
        }
        return transferred;
    }

    @Override
    public String afficherCaracteristiques() {
        StringBuilder sb = new StringBuilder(super.afficherCaracteristiques());
        if (pack != null) {
            sb.append(pack.afficherCaracteristiques());
        } else {
            sb.append("  Meute : aucune\n");
        }
        return sb.toString();
    }
}
