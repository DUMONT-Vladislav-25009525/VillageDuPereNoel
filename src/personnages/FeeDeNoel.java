package personnages;

public class FeeDeNoel extends Humanoide implements Travailleur, EtreFantastique{
    public FeeDeNoel(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie, enRepos);
    }

    @Override
    public String emettreSon(){
        return "Noël c'est vraiment magique !";
    }

    @Override
    public void agirEnEtreFantastique() {
        if (isEnRepos()) throw new IllegalStateException("Est actuellement dans un sommeil profond...");
        augmenterMagie(20);
        augmenterFaim(10);
        augmenterFatigue(10);
    }

    @Override
    public void travailler() {
        if (isEnRepos()) throw new IllegalStateException("Est actuellement dans un sommeil profond...");
        augmenterMagie(5);
        augmenterFaim(2);
        augmenterFatigue(4);
    }
}
