package personnages.creatures;

import personnages.Creature;
import personnages.Sexe;
import personnages.interfaces.EtreFantastique;

public class BonhommeDeNeige extends Creature implements EtreFantastique {
    private int fraicheur = 10;
    public BonhommeDeNeige(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie, enRepos);

    }

    public int getFraicheur() {
        return fraicheur;
    }

    public void augmenterFraicheur(){
        if (!isEnVie()) throw new IllegalStateException("Est décédé.");
        fraicheur = Math.min(10, fraicheur + 1);
    }

    public void baisserFraicheur(){
        if (!isEnVie()) throw new IllegalStateException("Est décédé.");
        fraicheur--;
        if (fraicheur == 0) mourir();
    }

    public boolean estEnInterieur(){
        if (!isEnVie()) throw new IllegalStateException("Est décédé.");
      if (getLocalisation() == null) return false;
      return true;
    }

    @Override
    public String emettreSon(){return "Est-ce qu'il fait vraiment froid?";}

    @Override
    public void agirEnEtreFantastique() {
        verifierNonRepos();
        augmenterMagie(20);
        augmenterFatigue(1);
        augmenterFaim(1);
    }
}
