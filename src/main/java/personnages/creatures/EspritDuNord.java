package personnages.creatures;

<<<<<<<< HEAD:src/main/java/personnages/EspritDuNord.java
import batiments.Batiment;

public class EspritDuNord extends Creature implements EtreFantastique{
    public EspritDuNord(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos, Batiment localisation) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie, enRepos, localisation);
========
import personnages.Creature;
import personnages.Sexe;
import personnages.interfaces.EtreFantastique;

public class EspritDuNord extends Creature implements EtreFantastique {
    public EspritDuNord(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie, enRepos);
>>>>>>>> origin/main:src/main/java/personnages/creatures/EspritDuNord.java
    }

    @Override
    public String emettreSon() {
        return "C'est le noooooooooooooooord.";
    }

    @Override
    public void agirEnEtreFantastique() {
        verifierNonRepos();
        augmenterMagie(40);
        augmenterFaim(15);
        augmenterFatigue(3);
    }
}
