package personnages.humanoides;

<<<<<<<< HEAD:src/main/java/personnages/EnfantVisiteur.java
import batiments.Batiment;

public class EnfantVisiteur extends Humanoide implements Divertissable{
    public EnfantVisiteur(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos, Batiment localisation) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie, enRepos, localisation);
========
import personnages.Humanoide;
import personnages.Sexe;
import personnages.interfaces.Divertissable;

public class EnfantVisiteur extends Humanoide implements Divertissable {
    public EnfantVisiteur(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie, enRepos);
>>>>>>>> origin/main:src/main/java/personnages/humanoides/EnfantVisiteur.java
    }

    @Override
    public String emettreSon(){
        return "J'adore Noël et les cadeaux !";
    }

    @Override
    public void seDivertir() {
        verifierNonRepos();
        augmenterMagie(40);
        augmenterFaim(20);
        augmenterFatigue(4);
    }
}
