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

    public boolean estEnInterieur(){
        return (getLocalisation() != null);
    }

    @Override
    protected String produireSon(){return "Est-ce qu'il fait vraiment froid?";}

    @Override
    public void agirEnEtreFantastique() {
        if (estEnInterieur()) baisserFraicheur();
        else augmenterFraicheur();
        verifierNonRepos();
        augmenterMagie(20);
        augmenterFatigue(1);
        augmenterFaim(1);
    }

    @Override
    public void seReposer(){
        if (estEnInterieur()) baisserFraicheur();
        else augmenterFraicheur();
        verifierEnVie();
        setEnRepos(true);
        baisserFatigue(10);
        baisserMagie(4);
    }

    @Override
    public void seMettreEnActivite(){
        if (estEnInterieur()) baisserFraicheur();
        else augmenterFraicheur();
        verifierEnVie();
        setEnRepos(false);
    }
}
