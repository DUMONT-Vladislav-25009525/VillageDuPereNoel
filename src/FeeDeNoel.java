public class FeeDeNoel extends Humanoide{
    public FeeDeNoel(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie) {
        super(nom, sexe, age, indicateurFaim, indicateurFatigue, indicateurMagie);
    }

    @Override
    public String emmetreSon(){
        return "Noël c'est vraiment magique !";
    }
}
