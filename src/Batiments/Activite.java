package Batiments;

import personnages.Divertissable;
import personnages.EtreFantastique;
import personnages.Personnage;
import personnages.Travailleur;

public enum Activite {
    SE_REPOSER,
    SE_RESTAURER,
    TRAVAILLER,
    SE_DIVERTIR,
    COMPORTEMENT_FANTASTIQUE;

    public void executer(Personnage p) {
    	if (p == null) return;

        switch (this) {
            case SE_REPOSER:
                System.out.println(p + " se repose");
                break;

            case SE_RESTAURER:
                System.out.println(p + " se restaure");
                break;

            case TRAVAILLER:
                if (p instanceof Travailleur) {
                    System.out.println(p + " travaille");
                }
                break;

            case SE_DIVERTIR:
                if (p instanceof Divertissable) {
                    System.out.println(p + " se divertit");
                }
                break;

            case COMPORTEMENT_FANTASTIQUE:
                if (p instanceof EtreFantastique) {
                    System.out.println(p + " adopte un comportement fantastique");
                }
                break;
                
            default:
                System.out.println("Activité inconnue");
                break;
        }
    }
}