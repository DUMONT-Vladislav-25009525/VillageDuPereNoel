package personnages;

public class Renne extends Creature{
    public Renne(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie);
    }

    @Override
    public String emettreSon() {
        return "Je suis un renne, ça pousse fort ici.";
    }


}
