package personnages;

public non-sealed abstract class Creature extends Personnage{
    public Creature(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie, enRepos);
    }

    public void devorer(Humanoide h){
        verifierNonRepos();
        if (h == null) throw new IllegalArgumentException("Il n'y a rien à manger");
        h.verifierEnVie();
        verifMemeEndroitQue(h);
        h.mourir();
    }
}
