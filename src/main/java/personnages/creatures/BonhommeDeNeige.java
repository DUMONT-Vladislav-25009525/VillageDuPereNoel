package personnages.creatures;

import personnages.Creature;
import personnages.Sexe;
import personnages.interfaces.EtreFantastique;

public class BonhommeDeNeige extends Creature implements EtreFantastique {
    public BonhommeDeNeige(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie, enRepos);
    }

    @Override
    public String emettreSon(){return "Est-ce qu'il fait vraiment froid?";}

    @Override
    public void agirEnEtreFantastique() {
        verifierNonRepos();
        augmenterMagie(20);
        augmenterFatigue(1);
        augmenterFaim(1);
    }
}
