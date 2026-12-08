package personnages;

import batiments.Batiment;

public class Renne extends Creature{
    public Renne(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie, enRepos);
    }

    @Override
    public String emettreSon() {
        return "Je suis un renne, ça pousse fort ici.";
    }


}
