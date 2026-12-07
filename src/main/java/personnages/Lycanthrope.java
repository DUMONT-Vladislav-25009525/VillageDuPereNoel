package personnages;

public class Lycanthrope extends Creature implements EtreFantastique{
    public Lycanthrope(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie, enRepos);
    }

    @Override
    public String emettreSon() {
        return "Je fais le loup très méchant.";
    }

    @Override
    public void agirEnEtreFantastique() {
        if (isEnRepos()) throw new IllegalStateException("Est actuellement dans un sommeil profond...");
        augmenterMagie(20);
        augmenterFaim(30);
        augmenterFatigue(8);
    }
}
