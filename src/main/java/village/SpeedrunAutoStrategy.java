package village;

import batiments.Batiment;
import batiments.types.Atelier;
import batiments.types.Boutique;
import batiments.types.BureauPoste;
import batiments.types.EcoleMagie;
import personnages.Personnage;
import personnages.creatures.lycanthropes.Lycanthrope;
import personnages.humanoides.ElfePostier;
import personnages.humanoides.EnfantVisiteur;
import personnages.humanoides.FeeDeNoel;
import personnages.humanoides.Lutin;
import personnages.interfaces.EtreFantastique;

/**
 * Aggressive strategy: prioritizes moving characters into magic-generating buildings as fast as possible.
 */
public class SpeedrunAutoStrategy implements AutoPlayStrategy {

    @Override
    public String getName() {
        return "Rapide (Speedrun)";
    }

    @Override
    public SantaCommand chooseNextAction(Village village, PereNoel santa) {
        Batiment workshop = findOpenBuilding(village, Atelier.class);
        Batiment postOffice = findOpenBuilding(village, BureauPoste.class);
        Batiment boutique = findOpenBuilding(village, Boutique.class);
        Batiment magicSchool = findOpenBuilding(village, EcoleMagie.class);

        for (Batiment origin : village.getBuildings()) {
            if (origin instanceof Atelier || origin instanceof BureauPoste
                    || origin instanceof Boutique || origin instanceof EcoleMagie) {
                continue;
            }
            for (Personnage p : origin.getPersonnages()) {
                if (!p.isEnVie() || p instanceof Lycanthrope) continue;
                if (p instanceof EnfantVisiteur && boutique != null) {
                    return new TransferCommand(santa, village, p, origin, boutique);
                }
                if ((p instanceof Lutin || p instanceof FeeDeNoel) && workshop != null) {
                    return new TransferCommand(santa, village, p, origin, workshop);
                }
                if (p instanceof ElfePostier && postOffice != null) {
                    return new TransferCommand(santa, village, p, origin, postOffice);
                }
                if (p instanceof EtreFantastique && magicSchool != null) {
                    return new TransferCommand(santa, village, p, origin, magicSchool);
                }
            }
        }
        return null;
    }

    private Batiment findOpenBuilding(Village village, Class<? extends Batiment> type) {
        for (Batiment b : village.getBuildings()) {
            if (type.isInstance(b) && b.estOuvert() && b.getPersonnages().size() < b.getCapaciteAccueil()) {
                return b;
            }
        }
        return null;
    }
}
