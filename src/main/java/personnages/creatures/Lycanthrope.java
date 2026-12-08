package personnages.creatures;

<<<<<<<< HEAD:src/main/java/personnages/Lycanthrope.java
import batiments.Batiment;

public class Lycanthrope extends Creature implements EtreFantastique{
    public Lycanthrope(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos, Batiment localisation) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie, enRepos, localisation);
========
import personnages.Creature;
import personnages.Sexe;
import personnages.interfaces.EtreFantastique;

public class Lycanthrope extends Creature implements EtreFantastique {
    public Lycanthrope(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie, enRepos);
>>>>>>>> origin/main:src/main/java/personnages/creatures/Lycanthrope.java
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
