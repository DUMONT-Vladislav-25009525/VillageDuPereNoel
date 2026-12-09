package personnages.creatures;

import personnages.Creature;
import personnages.Sexe;
import personnages.interfaces.EtreFantastique;

public class EspritDuNord extends Creature implements EtreFantastique {
    public EspritDuNord(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie, enRepos);
    }

    @Override
    protected String produireSon() {
        return "C'est le noooooooooooooooord.";
    }

    @Override
    public void agirEnEtreFantastique() {
        verifierNonRepos();
        augmenterMagie(40);
        augmenterFaim(15);
        if (!isEnVie()) return;
        augmenterFatigue(3);
    }
}
