package personnages.creatures.lycanthropes;

public enum Rank {
    ALPHA("α"),
    BETA("β"),
    GAMMA("γ"),
    DELTA("δ"),
    EPSILON("ε"),
    ZETA("ζ"),
    ETA("η"),
    THETA("θ"),
    IOTA("ι"),
    KAPPA("κ"),
    LAMBDA("λ"),
    MU("μ"),
    NU("ν"),
    XI("ξ"),
    OMICRON("ο"),
    PI("π"),
    RHO("ρ"),
    SIGMA("σ"),
    TAU("τ"),
    UPSILON("υ"),
    PHI("φ"),
    CHI("χ"),
    PSI("ψ"),
    OMEGA("ω");

    private final String symbol;

    Rank(String symbol) {
        this.symbol = symbol;
    }

    public String getSymbol() {
        return symbol;
    }

    public boolean isHigherThan(Rank other) {
        if (other == null) {
            throw new NullPointerException("Rank ne peut pas être null");
        }
        return ordinal() < other.ordinal();
    }

    public boolean isLowerThan(Rank other) {
        if (other == null) {
            throw new NullPointerException("Rank ne peut pas être null");
        }
        return ordinal() > other.ordinal();
    }

    public Rank getLowerRank() {
        Rank[] ranks = values();
        int lowerRankIndex = ordinal() + 1;
        if (lowerRankIndex >= ranks.length) {
            throw new IllegalStateException("OMEGA est déjà le rang le plus bas");
        }
        return ranks[lowerRankIndex];
    }

    public Rank getHigherRank() {
        int higherRankIndex = ordinal() - 1;
        if (higherRankIndex < 0) {
            throw new IllegalStateException("ALPHA est le rang le plus élevé et n'a pas de rang supérieur");
        }
        return values()[higherRankIndex];
    }

    @Override
    public String toString() {
        return symbol;
    }
}
