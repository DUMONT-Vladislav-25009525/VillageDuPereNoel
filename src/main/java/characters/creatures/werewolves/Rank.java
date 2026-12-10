package characters.creatures.werewolves;

/** Represents Rank in the Santa's Village simulation. */
public enum Rank {
    /** Enum constant ALPHA. */
    ALPHA("α"),
    /** Enum constant BETA. */
    BETA("β"),
    /** Enum constant GAMMA. */
    GAMMA("γ"),
    /** Enum constant DELTA. */
    DELTA("δ"),
    /** Enum constant EPSILON. */
    EPSILON("ε"),
    /** Enum constant ZETA. */
    ZETA("ζ"),
    /** Enum constant ETA. */
    ETA("η"),
    /** Enum constant THETA. */
    THETA("θ"),
    /** Enum constant IOTA. */
    IOTA("ι"),
    /** Enum constant KAPPA. */
    KAPPA("κ"),
    /** Enum constant LAMBDA. */
    LAMBDA("λ"),
    /** Enum constant MU. */
    MU("μ"),
    /** Enum constant NU. */
    NU("ν"),
    /** Enum constant XI. */
    XI("ξ"),
    /** Enum constant OMICRON. */
    OMICRON("ο"),
    /** Enum constant PI. */
    PI("π"),
    /** Enum constant RHO. */
    RHO("ρ"),
    /** Enum constant SIGMA. */
    SIGMA("σ"),
    /** Enum constant TAU. */
    TAU("τ"),
    /** Enum constant UPSILON. */
    UPSILON("υ"),
    /** Enum constant PHI. */
    PHI("φ"),
    /** Enum constant CHI. */
    CHI("χ"),
    /** Enum constant PSI. */
    PSI("ψ"),
    /** Enum constant OMEGA. */
    OMEGA("ω");

    private final String symbol;

    Rank(String symbol) {
        this.symbol = symbol;
    }

    /** Executes getSymbol. */
    public String getSymbol() {
        return symbol;
    }

    /** Executes isHigherThan. */
    public boolean isHigherThan(Rank other) {
        if (other == null) {
            throw new NullPointerException("Rank ne peut pas être null");
        }
        return ordinal() < other.ordinal();
    }

    /** Executes isLowerThan. */
    public boolean isLowerThan(Rank other) {
        if (other == null) {
            throw new NullPointerException("Rank ne peut pas être null");
        }
        return ordinal() > other.ordinal();
    }

    /** Executes getLowerRank. */
    public Rank getLowerRank() {
        Rank[] ranks = values();
        int lowerRankIndex = ordinal() + 1;
        if (lowerRankIndex >= ranks.length) {
            throw new IllegalStateException("OMEGA est déjà le rang le plus bas");
        }
        return ranks[lowerRankIndex];
    }

    /** Executes getHigherRank. */
    public Rank getHigherRank() {
        int higherRankIndex = ordinal() - 1;
        if (higherRankIndex < 0) {
            throw new IllegalStateException("ALPHA est le rang le plus élevé et n'a pas de rang supérieur");
        }
        return values()[higherRankIndex];
    }

    @Override
    /** Executes toString. */
    public String toString() {
        return symbol;
    }
}
