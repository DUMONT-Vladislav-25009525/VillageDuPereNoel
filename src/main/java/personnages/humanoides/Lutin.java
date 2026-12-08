package personnages.humanoides;

import personnages.Humanoide;
import personnages.Sexe;
import personnages.interfaces.Divertissable;
import personnages.interfaces.EtreFantastique;
import personnages.interfaces.Travailleur;

public class Lutin extends Humanoide implements Divertissable, Travailleur, EtreFantastique {
    public Lutin(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie, enRepos);
    }

    @Override
    public String emettreSon(){
        return "J'adore travailler pour le Pere Noël !";
    }

    @Override
    public void seDivertir() {
        verifierNonRepos();
        augmenterMagie(5);
        augmenterFaim(15);
        augmenterFatigue(5);
    }

    @Override
    public void agirEnEtreFantastique() {
        verifierNonRepos();
        augmenterMagie(15);
        augmenterFaim(10);
        augmenterFatigue(10);
    }

    @Override
    public void travailler() {
        verifierNonRepos();
        augmenterMagie(8);
        augmenterFaim(6);
        augmenterFatigue(16);
    }
}
