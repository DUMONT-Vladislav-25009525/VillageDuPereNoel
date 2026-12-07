package personnages;

public class ElfePostier extends Humanoide implements Travailleur{
    public ElfePostier(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie, enRepos);
    }

    @Override
    public String emettreSon(){
        return "Je suis le postier. Mon courrier est précieux";
    }

    @Override
    public void travailler() {
        if (isEnRepos()) throw new IllegalStateException("Est actuellement dans un sommeil profond...");
        augmenterMagie(5);
        augmenterFatigue(15);
        augmenterFaim(5);
    }
}
