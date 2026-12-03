package personnages;

public class EnfantVisiteur extends Humanoide implements Divertissable{
    public EnfantVisiteur(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie);
    }

    @Override
    public String emettreSon(){
        return "J'adore Noël et les cadeaux !";
    }
}
