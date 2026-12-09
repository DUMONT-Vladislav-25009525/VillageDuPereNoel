package personnages.humanoides;

import personnages.Humanoide;
import personnages.Sexe;
import personnages.interfaces.Travailleur;

public class ElfePostier extends Humanoide implements Travailleur {
    public ElfePostier(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie, enRepos);
    }

    @Override
    protected String produireSon(){
        return "Je suis le postier. Mon courrier est précieux";
    }

    @Override
    public void travailler() {
        verifierNonRepos();
        augmenterMagie(5);
        augmenterFatigue(15);
        if (!isEnVie()) return;
        augmenterFaim(5);
    }
}
