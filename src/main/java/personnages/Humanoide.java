package personnages;

import batiments.Batiment;

public abstract class Humanoide extends Personnage{
    public Humanoide(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos, Batiment localisation) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie, enRepos, localisation);
    }
}
