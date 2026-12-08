package personnages.humanoides;

public enum Farce {
    LAIT_MAGIQUE(8),
    SOUPE_AU_BAS(10),
    PAPIER_TOILETTE_ROULE(15),
    YEUX_REMUANTS(5),
    TYROLIENNE(20);

    private final int niveau;

    Farce(int niveau) {
        this.niveau = niveau;
    }

    public int getNiveau() {
        return niveau;
    }
}