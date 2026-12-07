package personnages;

import batiments.Batiment;

public abstract class Personnage {
    private String nom;
    private Sexe sexe;
    private int age;
    private int indicateurFaim;
    private int indicateurFatigue;
    private int indicateurMagie;
    private boolean enRepos;

    public Personnage(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos) {
        this.nom = nom;
        this.sexe = sexe;
        this.age = age;
        this.indicateurFaim = indicateurFaim;
        this.indicateurFatigue = indicateurFatigue;
        this.indicateurMagie = indicateurMagie;
        this.enRepos = enRepos;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Sexe getSexe() {
        return sexe;
    }

    public void setSexe(Sexe sexe) {
        this.sexe = sexe;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getIndicateurFaim() {
        return indicateurFaim;
    }

    public void setIndicateurFaim(int indicateurFaim) {
        this.indicateurFaim = indicateurFaim;
    }

    public int getIndicateurFatigue() {
        return indicateurFatigue;
    }

    public void setIndicateurFatigue(int indicateurFatigue) {
        this.indicateurFatigue = indicateurFatigue;
    }

    public int getIndicateurMagie() {
        return indicateurMagie;
    }

    public void setIndicateurMagie(int indicateurMagie) {
        this.indicateurMagie = indicateurMagie;
    }

    public boolean isEnRepos() {
        return enRepos;
    }

    public void setEnRepos(boolean enRepos) {
        this.enRepos = enRepos;
    }

    public abstract String emettreSon();

    public void seDeplacer(Batiment batiment){}

    public void augmenterFaim(int i){
        indicateurFaim = Math.min(indicateurFaim + i, 100);
    }

    public void seRestaurer(Nourriture nourriture){
        if (nourriture == null) throw new IllegalArgumentException("Nourriture ne peut pas être nul");
        if (enRepos) {
            System.out.println("Ne peut pas manger en se reposant");
            return;
        }
        indicateurFaim = Math.max(0, indicateurFaim - nourriture.getValeurNutritive());
    }

    public void seReposer(){
        setEnRepos(true);
    }

    public void seMettreEnActivite(){
        setEnRepos(false);
    }

    public void augmenterFatigue(int i){
        indicateurFatigue = Math.min(indicateurFatigue + i, 100);
    }

    public void baisserFatigue(int i){
        indicateurFatigue = Math.max(0, indicateurFatigue - i);
    }

    public void augmenterMagie(int i){
        indicateurMagie = Math.min(indicateurMagie + i, 100);
    }

    public void baisserMagie(int i){
        indicateurMagie = Math.max(0, indicateurMagie - i);
    }

    @Override
    public String toString() {
        return "Personnage{" +
                "nom='" + nom + '\'' +
                ", sexe=" + sexe +
                ", age=" + age +
                ", indicateurFaim=" + indicateurFaim +
                ", indicateurFatigue=" + indicateurFatigue +
                ", indicateurMagie=" + indicateurMagie +
                ", enRepos=" + enRepos +
                '}';
    }
}
