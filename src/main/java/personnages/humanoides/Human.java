package personnages.humanoides;

import personnages.Humanoide;
import personnages.Sexe;

public class Human extends Humanoide {
    public Human(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue,
                 int indicateurMagie, boolean enRepos) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie, enRepos);
    }

    @Override
    protected String produireSon() {
        return "Je suis un humain!";
    }
}
