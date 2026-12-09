package personnages.creatures;

import personnages.Creature;
import personnages.Sexe;
import personnages.interfaces.EtreFantastique;

public class Lycanthrope extends Creature implements EtreFantastique {
    public Lycanthrope(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie, enRepos);
    }

    @Override
    protected String produireSon() {
        return "Je fais le loup très méchant.";
    }

    @Override
    public void agirEnEtreFantastique() {
        verifierNonRepos();
        augmenterMagie(20);
        augmenterFaim(30);
        if (!isEnVie()) return;
        augmenterFatigue(8);
    }
}
