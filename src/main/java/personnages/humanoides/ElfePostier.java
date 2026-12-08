package personnages.humanoides;

<<<<<<<< HEAD:src/main/java/personnages/ElfePostier.java
import batiments.Batiment;

public class ElfePostier extends Humanoide implements Travailleur{
    public ElfePostier(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos, Batiment localisation) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie, enRepos, localisation);
========
import personnages.Humanoide;
import personnages.Sexe;
import personnages.interfaces.Travailleur;

public class ElfePostier extends Humanoide implements Travailleur {
    public ElfePostier(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie, enRepos);
>>>>>>>> origin/main:src/main/java/personnages/humanoides/ElfePostier.java
    }

    @Override
    public String emettreSon(){
        return "Je suis le postier. Mon courrier est précieux";
    }

    @Override
    public void travailler() {
        verifierNonRepos();
        augmenterMagie(5);
        augmenterFatigue(15);
        augmenterFaim(5);
    }
}
