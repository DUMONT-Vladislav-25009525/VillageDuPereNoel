package personnages;

public abstract class Humanoide extends Personnage{
    public Humanoide(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie);
    }
}
