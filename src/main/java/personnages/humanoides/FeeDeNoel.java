package personnages.humanoides;

import personnages.Humanoide;
import personnages.Sexe;
import personnages.interfaces.EtreFantastique;
import personnages.interfaces.Travailleur;

public class FeeDeNoel extends Humanoide implements Travailleur, EtreFantastique {
    public FeeDeNoel(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie, enRepos);
    }

    @Override
    protected String produireSon(){
        return "Noël c'est vraiment magique !";
    }

    @Override
    public void agirEnEtreFantastique() {
        verifierNonRepos();
        augmenterMagie(20);
        augmenterFaim(10);
        if (!isEnVie()) return;
        augmenterFatigue(10);
    }

    @Override
    public void travailler() {
        verifierNonRepos();
        augmenterMagie(5);
        augmenterFaim(2);
        if (!isEnVie()) return;
        augmenterFatigue(4);
    }
}
