package personnages;

import batiments.Batiment;

public sealed abstract class Personnage permits Humanoide, Creature {
    private String nom;
    private Sexe sexe;
    private int age;
    private int indicateurFaim = 0;
    private int indicateurFatigue = 0;
    private int indicateurMagie = 0;
    private boolean enRepos;
    private Batiment localisation = null; // null = exterieur
    private boolean enVie = true;
    private Bruyance bruyance = Bruyance.CALME;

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
        if (this.indicateurFaim == 100) {
            mourir();
        }
    }

    public int getIndicateurFatigue() {
        return indicateurFatigue;
    }

    public void setIndicateurFatigue(int indicateurFatigue) {
        this.indicateurFatigue =  Math.clamp(indicateurFatigue, 0, 100);
        if (this.indicateurFatigue == 100) {
            mourir();
        }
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

    public void verifierEnVie() {
        if (!isEnVie()) {
            throw new IllegalStateException("Est décédé.");
        }
    }

    public void mourir() {
        setBruyance(Bruyance.CALME);
        enVie = false;
        if (localisation != null) {
            localisation.quitter(this);
        }
    }

    public final String emettreSon() {
        verifierEnVie();
        if (!isEnRepos()) {
            setBruyance(Bruyance.BRUYANT);
        }
        return produireSon();
    }

    protected abstract String produireSon();

    public Bruyance getBruyance() {
        return bruyance;
    }

    public void setBruyance(Bruyance bruyance) {
        this.bruyance = bruyance;
    }

    public void etreBruyant(){
        verifierNonRepos();
        setBruyance(Bruyance.BRUYANT);
    }

    public boolean isBruyant(){
        if (bruyance == Bruyance.BRUYANT) return true;
        return false;
    }

    public void seDeplacer(Batiment batiment) {
        verifierEnVie();
        setBruyance(Bruyance.CALME);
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

    public boolean auMemeEndroitQue(Personnage p){
        if (p == null) return false;
        return p.getLocalisation() == getLocalisation();
    }

    public void verifMemeEndroitQue(Personnage p){
        if (!auMemeEndroitQue(p)) throw new IllegalStateException("Ne sont pas au même endroit");
    }

    public void augmenterFaim(int i){
        verifierEnVie();
        if (i < 0) throw new IllegalArgumentException("i doit être >= 0");
        setIndicateurFaim(indicateurFaim + i);
    }

    public void seRestaurer(Nourriture nourriture){
        verifierNonRepos();
        if (nourriture == null) throw new IllegalArgumentException("Nourriture ne peut pas être nul");
        indicateurFaim = Math.max(0, indicateurFaim - nourriture.getValeurNutritive());
    }

    public void seReposer(){
        verifierEnVie();
        setBruyance(Bruyance.CALME);
        setEnRepos(true);
        baisserFatigue(10);
        baisserMagie(4);
    }

    public void verifierNonRepos(){
        verifierEnVie();
        if (isEnRepos()) throw new IllegalStateException("Est actuellement dans un sommeil profond...");
    }

    public void seMettreEnActivite(){
        verifierEnVie();
        setEnRepos(false);
        etreBruyant();
    }

    public void augmenterFatigue(int i){
        verifierEnVie();
        if (i < 0) throw new IllegalArgumentException("i doit être >= 0");
        setIndicateurFatigue(indicateurFatigue + i);
    }

    public void baisserFatigue(int i){
        verifierEnVie();
        if (i < 0) throw new IllegalArgumentException("i doit être >= 0");
        indicateurFatigue = Math.max(0, indicateurFatigue - i);
    }

    public void augmenterMagie(int i){
        verifierEnVie();
        if (i < 0) throw new IllegalArgumentException("i doit être >= 0");
        indicateurMagie = Math.min(indicateurMagie + i, 100);
    }

    public void baisserMagie(int i){
        verifierEnVie();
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
                ", localisation=" + localisation +
                ", enVie=" + enVie +
                ", bruyance=" + bruyance +
                '}';
    }
}
