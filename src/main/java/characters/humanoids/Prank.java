package characters.humanoids;

/** Represents Prank in the Santa's Village simulation. */
public enum Prank {
    /** Enum constant MAGIC_MILK. */
    MAGIC_MILK(8),
    /** Enum constant SOCK_SOUP. */
    SOCK_SOUP(10),
    /** Enum constant TOILET_PAPER_ROLL. */
    TOILET_PAPER_ROLL(15),
    /** Enum constant GOOGLY_EYES. */
    GOOGLY_EYES(5),
    /** Enum constant ZIPLINE. */
    ZIPLINE(20);

    private final int niveau;

    Prank(int niveau) {
        this.niveau = niveau;
    }

    /** Executes getLevel. */
    public int getLevel() {
        return niveau;
    }
}
