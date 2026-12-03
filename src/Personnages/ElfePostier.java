package Personnages;

public class ElfePostier extends Humanoide{
    public ElfePostier(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie);
    }

    @Override
    public String emettreSon(){
        return "Drelin-drelin, voilà du courrier !";
    }
}
