package personnages;

public class EnfantVisiteur extends Humanoide implements Divertissable{
    public EnfantVisiteur(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie, enRepos);
    }

    @Override
    public String emettreSon(){
        return "J'adore Noël et les cadeaux !";
    }

    @Override
    public void seDivertir() {
        if (isEnRepos()) throw new IllegalStateException("Est actuellement dans un sommeil profond...");
        augmenterMagie(40);
        augmenterFaim(20);
        augmenterFatigue(4);
    }
}
