package personnages.creatures;

import personnages.Creature;
import personnages.Sexe;

public class Renne extends Creature {
    public Renne(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie, enRepos);
    }

    @Override
    protected String produireSon() {
        return "Je suis un renne, ça pousse fort ici.";
    }


}
