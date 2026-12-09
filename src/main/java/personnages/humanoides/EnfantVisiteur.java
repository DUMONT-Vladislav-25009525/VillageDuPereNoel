package personnages.humanoides;

import personnages.Humanoide;
import personnages.Sexe;
import personnages.interfaces.Divertissable;

public class EnfantVisiteur extends Humanoide implements Divertissable {
    public EnfantVisiteur(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie, enRepos);
    }

    @Override
    protected String produireSon(){
        return "J'adore Noël et les cadeaux !";
    }

    @Override
    public void seDivertir() {
        verifierNonRepos();
        augmenterMagie(40);
        augmenterFaim(20);
        if (!isEnVie()) return;
        augmenterFatigue(4);
    }
}
