package village;

import batiments.Batiment;
import batiments.types.*;
import personnages.Humanoide;
import personnages.Personnage;
import personnages.creatures.BonhommeDeNeige;
import personnages.creatures.lycanthropes.Lycanthrope;
import personnages.humanoides.ElfePostier;
import personnages.humanoides.EnfantVisiteur;
import personnages.humanoides.FeeDeNoel;
import personnages.humanoides.Lutin;
import personnages.interfaces.EtreFantastique;

/**
 * Cautious strategy: saves characters in danger first, separates wolves, then maximizes magic.
 */
public class BalancedAutoStrategy implements AutoPlayStrategy {

    @Override
    public String getName() {
        return "Prudente";
    }

    @Override
    public SantaCommand chooseNextAction(Village village, PereNoel santa) {
        Batiment candyShop = findBuilding(village, Confiserie.class);
        Batiment playground = findBuilding(village, AireDeJeux.class);
        Batiment workshop = findBuilding(village, Atelier.class);
        Batiment postOffice = findBuilding(village, BureauPoste.class);
        Batiment boutique = findBuilding(village, Boutique.class);
        Batiment magicSchool = findBuilding(village, EcoleMagie.class);

        // 1. Save characters in immediate danger
        for (Batiment origin : village.getBuildings()) {
            for (Personnage p : origin.getPersonnages()) {
                if (!p.isEnVie()) continue;
                if (p instanceof BonhommeDeNeige s && !(origin instanceof AireDeJeux) && s.getFraicheur() <= 40
                        && playground != null && origin != playground) {
                    return new TransferCommand(santa, village, p, origin, playground);
                }
                if (p.getIndicateurFaim() >= 70 && candyShop != null && origin != candyShop) {
                    return new TransferCommand(santa, village, p, origin, candyShop);
                }
                if (p.getIndicateurFatigue() >= 70) {
                    Batiment rest = findRestBuilding(village, p, origin);
                    if (rest != null) {
                        return new TransferCommand(santa, village, p, origin, rest);
                    }
                }
            }
        }

        // 2. Separate humanoids from wolves
        for (Batiment origin : village.getBuildings()) {
            boolean hasWolf = origin.getPersonnages().stream().anyMatch(p -> p instanceof Lycanthrope);
            if (!hasWolf) continue;
            for (Personnage p : origin.getPersonnages()) {
                if (p instanceof Humanoide && candyShop != null && origin != candyShop) {
                    return new TransferCommand(santa, village, p, origin, candyShop);
                }
            }
        }

        // 3. Send rested/fed workers to magic-generating buildings
        for (Batiment origin : village.getBuildings()) {
            if (origin instanceof Atelier || origin instanceof BureauPoste
                    || origin instanceof Boutique || origin instanceof EcoleMagie) {
                continue;
            }
            for (Personnage p : origin.getPersonnages()) {
                if (!p.isEnVie() || p.getIndicateurFaim() >= 60 || p.getIndicateurFatigue() >= 60) {
                    continue;
                }
                if (p instanceof EnfantVisiteur && boutique != null && origin != boutique) {
                    return new TransferCommand(santa, village, p, origin, boutique);
                }
                if ((p instanceof Lutin || p instanceof FeeDeNoel) && workshop != null && origin != workshop) {
                    return new TransferCommand(santa, village, p, origin, workshop);
                }
                if (p instanceof ElfePostier && postOffice != null && origin != postOffice) {
                    return new TransferCommand(santa, village, p, origin, postOffice);
                }
                if (p instanceof EtreFantastique && !(p instanceof Lycanthrope)
                        && magicSchool != null && origin != magicSchool) {
                    return new TransferCommand(santa, village, p, origin, magicSchool);
                }
            }
        }
        return null;
    }

    private Batiment findBuilding(Village village, Class<? extends Batiment> type) {
        for (Batiment b : village.getBuildings()) {
            if (type.isInstance(b) && b.estOuvert() && b.getPersonnages().size() < b.getCapaciteAccueil()) {
                return b;
            }
        }
        return null;
    }

    private Batiment findRestBuilding(Village village, Personnage p, Batiment origin) {
        Class<? extends Batiment> targetType = (p instanceof Humanoide) ? Chalet.class : Enclos.class;
        for (Batiment b : village.getBuildings()) {
            if (targetType.isInstance(b) && b != origin && b.estOuvert()
                    && b.getPersonnages().size() < b.getCapaciteAccueil()) {
                return b;
            }
        }
        return null;
    }
}
