package personnages;

import batiments.Batiment;

public class Lycanthrope extends Creature implements EtreFantastique{
    public Lycanthrope(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos, Batiment localisation) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie, enRepos, localisation);
    }

    @Override
    public String emettreSon() {
        return "Je fais le loup très méchant.";
    }

    @Override
    public void agirEnEtreFantastique() {
        verifierNonRepos();
        augmenterMagie(20);
        augmenterFaim(30);
        augmenterFatigue(8);
    }
}
