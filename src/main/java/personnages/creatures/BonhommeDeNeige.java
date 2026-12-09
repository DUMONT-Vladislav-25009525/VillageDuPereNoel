package personnages.creatures;

import personnages.Bruyance;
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
        verifierEnVie();
        fraicheur = Math.min(10, fraicheur + 1);
    }

    public void baisserFraicheur() {
        verifierEnVie();
        fraicheur = Math.max(0, fraicheur - 1);
        if (fraicheur == 0) {
            mourir();
        }
    }

    private void mettreAJourFraicheur() {
        if (estEnInterieur()) {
            baisserFraicheur();
        } else {
            augmenterFraicheur();
        }
    }

    public boolean estEnInterieur(){
        return (getLocalisation() != null);
    }

    @Override
    protected String produireSon(){return "Est-ce qu'il fait vraiment froid?";}

    @Override
    public void agirEnEtreFantastique() {
        verifierNonRepos();
        mettreAJourFraicheur();
        if (!isEnVie()) return;
        augmenterMagie(20);
        augmenterFatigue(1);
        if (!isEnVie()) return;
        augmenterFaim(1);
    }

    @Override
    public void seReposer() {
        verifierEnVie();
        setBruyance(Bruyance.CALME);
        mettreAJourFraicheur();
        if (!isEnVie()) return;
        setEnRepos(true);
        baisserFatigue(10);
        baisserMagie(4);
    }

    @Override
    public void seMettreEnActivite(){
        verifierEnVie();
        setBruyance(Bruyance.BRUYANT);
        setEnRepos(false);
    }
}
