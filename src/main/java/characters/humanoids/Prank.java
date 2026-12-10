package characters.humanoids;

public enum Prank {
    MAGIC_MILK(8),
    SOCK_SOUP(10),
    TOILET_PAPER_ROLL(15),
    GOOGLY_EYES(5),
    ZIPLINE(20);

    private final int niveau;

    Prank(int niveau) {
        this.niveau = niveau;
    }

    public int getLevel() {
        return niveau;
    }
}