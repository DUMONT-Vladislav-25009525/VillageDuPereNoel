package batiments;

import personnages.interfaces.Divertissable;
import personnages.interfaces.EtreFantastique;
import personnages.Nourriture;
import personnages.Personnage;
import personnages.interfaces.Travailleur;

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
                p.seReposer();
                System.out.println(p + " se repose");
                break;

            case SE_RESTAURER:
                if (p.isEnRepos()) {
                    p.seMettreEnActivite();
                }
                p.seRestaurer(Nourriture.BISCUITS);
                System.out.println(p + " se restaure");
                break;

            case TRAVAILLER:
                if (p instanceof Travailleur) {
                    p.seMettreEnActivite();
                    ((Travailleur) p).travailler();
                    System.out.println(p + " travaille");
                }
                break;

            case SE_DIVERTIR:
                if (p instanceof Divertissable) {
                    p.seMettreEnActivite();
                    ((Divertissable) p).seDivertir();
                    System.out.println(p + " se divertit");
                }
                break;

            case COMPORTEMENT_FANTASTIQUE:
                if (p instanceof EtreFantastique) {
                    p.seMettreEnActivite();
                    ((EtreFantastique) p).agirEnEtreFantastique();
                    System.out.println(p + " adopte un comportement fantastique");
                }
                break;
                
            default:
                System.out.println("Activité inconnue");
                break;
        }
    }
}