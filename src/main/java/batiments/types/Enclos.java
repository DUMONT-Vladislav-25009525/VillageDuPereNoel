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

import java.util.List;

public class Enclos extends Batiment {

    private static final double SUPERFICIE = 120.0;
    private static final int CAPACITE = 15;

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
        return pack;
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
        if (this.pack != null) {
            return false;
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
        for (Personnage p : getPersonnages()) {
            if (p instanceof Lycanthrope l && l.getPack() != newPack) {
                newPack.add(l);
            }
        }
        return true;
    }

    @Override
    protected void degradation() {
        super.degradation();
        for (Personnage p : getPersonnages()) {
            if (p instanceof Lycanthrope l && l.isEnVie()) {
                if (this.pack == null && l.getPack() != null) {
                    this.pack = l.getPack();
                } else if (this.pack != null && l.getPack() != this.pack) {
                    this.pack.add(l);
                }
            }
        }
    }

    @Override
    public boolean quitter(Personnage p) {
        if (p instanceof Lycanthrope l && pack != null && pack.getMembers().contains(l)) {
            pack.remove(l);
        }
        return super.quitter(p);
    }

    @Override
    public boolean transferer(Personnage p, Batiment destination) {
        if (p instanceof Lycanthrope l && pack != null && pack.getMembers().contains(l)) {
            if (l.isEnVie() && pack.isInAlphaCouple(l)) {
                throw new IllegalStateException("Cannot transfer an alpha couple member without reorganizing the pack");
            }
        }
        boolean transferred = super.transferer(p, destination);
        if (transferred && p instanceof Lycanthrope l && pack != null) {
            pack.remove(l);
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
