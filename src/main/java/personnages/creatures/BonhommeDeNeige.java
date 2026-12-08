package personnages.creatures;

<<<<<<<< HEAD:src/main/java/personnages/BonhommeDeNeige.java
import batiments.Batiment;

public class BonhommeDeNeige extends Creature implements EtreFantastique{
    public BonhommeDeNeige(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos, Batiment localisation) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie, enRepos, localisation);
========
import personnages.Creature;
import personnages.Sexe;
import personnages.interfaces.EtreFantastique;

public class BonhommeDeNeige extends Creature implements EtreFantastique {
    public BonhommeDeNeige(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie, enRepos);
>>>>>>>> origin/main:src/main/java/personnages/creatures/BonhommeDeNeige.java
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
