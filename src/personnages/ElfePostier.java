package personnages;

public class ElfePostier extends Humanoide implements Travailleur{
    public ElfePostier(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie);
    }

    @Override
    public String emettreSon(){
        return "Je suis le postier. Mon courrier est précieux";
    }
}
