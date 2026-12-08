package personnages.creatures;

<<<<<<<< HEAD:src/main/java/personnages/Renne.java
import batiments.Batiment;

public class Renne extends Creature{
    public Renne(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos, Batiment localisation) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie, enRepos, localisation);
========
import personnages.Creature;
import personnages.Sexe;

public class Renne extends Creature {
    public Renne(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie, enRepos);
>>>>>>>> origin/main:src/main/java/personnages/creatures/Renne.java
    }

    @Override
    public String emettreSon() {
        return "Je suis un renne, ça pousse fort ici.";
    }


}
