package personnages.humanoides;

<<<<<<<< HEAD:src/main/java/personnages/FeeDeNoel.java
import batiments.Batiment;

public class FeeDeNoel extends Humanoide implements Travailleur, EtreFantastique{
    public FeeDeNoel(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos, Batiment localisation) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie, enRepos, localisation);
========
import personnages.Humanoide;
import personnages.Sexe;
import personnages.interfaces.EtreFantastique;
import personnages.interfaces.Travailleur;

public class FeeDeNoel extends Humanoide implements Travailleur, EtreFantastique {
    public FeeDeNoel(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie, enRepos);
>>>>>>>> origin/main:src/main/java/personnages/humanoides/FeeDeNoel.java
    }

    @Override
    public String emettreSon(){
        return "Noël c'est vraiment magique !";
    }

    @Override
    public void agirEnEtreFantastique() {
        verifierNonRepos();
        augmenterMagie(20);
        augmenterFaim(10);
        augmenterFatigue(10);
    }

    @Override
    public void travailler() {
        verifierNonRepos();
        augmenterMagie(5);
        augmenterFaim(2);
        augmenterFatigue(4);
    }
}
