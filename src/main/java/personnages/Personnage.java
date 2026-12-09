package personnages;

import batiments.Batiment;

public abstract class Personnage {
    private String nom;
    private Sexe sexe;
    private int age;
    private int indicateurFaim = 0;
    private int indicateurFatigue = 0;
    private int indicateurMagie = 0;
    private boolean enRepos;
    private Batiment localisation = null; // null = exterieur
    private boolean enVie = true;

    public Personnage(String nom, Sexe sexe, int age, int indicateurFaim, int indicateurFatigue, int indicateurMagie, boolean enRepos) {
        this.nom = nom;
        this.sexe = sexe;
        setAge(age);
        setIndicateurFaim(indicateurFaim);
        setIndicateurFatigue(indicateurFatigue);
        setIndicateurMagie(indicateurMagie);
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
        this.age = Math.max(0,age);
    }

    public int getIndicateurFaim() {
        return indicateurFaim;
    }

    public void setIndicateurFaim(int indicateurFaim) {
        this.indicateurFaim = Math.clamp(indicateurFaim, 0, 100);
    }

    public int getIndicateurFatigue() {
        return indicateurFatigue;
    }

    public void setIndicateurFatigue(int indicateurFatigue) {
        this.indicateurFatigue =  Math.clamp(indicateurFatigue, 0, 100);
    }

    public int getIndicateurMagie() {
        return indicateurMagie;
    }

    public void setIndicateurMagie(int indicateurMagie) {
        this.indicateurMagie =  Math.clamp(indicateurMagie, 0, 100);
    }

    public Batiment getLocalisation() {
        return localisation;
    }

    public void setLocalisation(Batiment localisation) {
        this.localisation = localisation;
    }

    public boolean isEnRepos() {
        return enRepos;
    }

    public void setEnRepos(boolean enRepos) {
        this.enRepos = enRepos;
    }

    public boolean isEnVie() {
        return enVie;
    }

    public void setEnVie(boolean enVie) {
        this.enVie = enVie;
    }

    public void mourir() {
        enVie = false;
    }

    public abstract String emettreSon();

    public void seDeplacer(Batiment batiment) {
        if (!isEnVie()) throw new IllegalStateException("Est décédé.");
        if (localisation != null) {
            if (batiment == null) {
                localisation.quitter(this);
                return;
            }
            localisation.transferer(this, batiment);
        } else if (batiment != null) {
            batiment.accueillir(this);
        }
    }

    public void augmenterFaim(int i){
        if (!isEnVie()) throw new IllegalStateException("Est décédé.");
        if (i < 0) throw new IllegalArgumentException("i doit être >= 0");
        indicateurFaim = Math.min(indicateurFaim + i, 100);
    }

    public void seRestaurer(Nourriture nourriture){
        if (!isEnVie()) throw new IllegalStateException("Est décédé.");
        verifierNonRepos();
        if (nourriture == null) throw new IllegalArgumentException("Nourriture ne peut pas être nul");
        indicateurFaim = Math.max(0, indicateurFaim - nourriture.getValeurNutritive());
    }

    public void seReposer(){
        if (!isEnVie()) throw new IllegalStateException("Est décédé.");
        setEnRepos(true);
        baisserFatigue(10);
        baisserMagie(4);
    }

    public void verifierNonRepos(){
        if (!isEnVie()) throw new IllegalStateException("Est décédé.");
        if (isEnRepos()) throw new IllegalStateException("Est actuellement dans un sommeil profond...");
    }

    public void seMettreEnActivite(){
        if (!isEnVie()) throw new IllegalStateException("Est décédé.");
        setEnRepos(false);
    }

    public void augmenterFatigue(int i){
        if (!isEnVie()) throw new IllegalStateException("Est décédé.");
        if (i < 0) throw new IllegalArgumentException("i doit être >= 0");
        indicateurFatigue = Math.min(indicateurFatigue + i, 100);
    }

    public void baisserFatigue(int i){
        if (!isEnVie()) throw new IllegalStateException("Est décédé.");
        if (i < 0) throw new IllegalArgumentException("i doit être >= 0");
        indicateurFatigue = Math.max(0, indicateurFatigue - i);
    }

    public void augmenterMagie(int i){
        if (!isEnVie()) throw new IllegalStateException("Est décédé.");
        if (i < 0) throw new IllegalArgumentException("i doit être >= 0");
        indicateurMagie = Math.min(indicateurMagie + i, 100);
    }

    public void baisserMagie(int i){
        if (!isEnVie()) throw new IllegalStateException("Est décédé.");
        if (i < 0) throw new IllegalArgumentException("i doit être >= 0");
        indicateurMagie = Math.max(0, indicateurMagie - i);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{" +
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
