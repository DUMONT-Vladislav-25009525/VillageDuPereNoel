package personnages;

public class Lutin extends Humanoide{
    public Lutin(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie);
    }

    @Override
    public String emettreSon(){
        return "J'adore travailler pour le Pere Noël !";
    }
}
