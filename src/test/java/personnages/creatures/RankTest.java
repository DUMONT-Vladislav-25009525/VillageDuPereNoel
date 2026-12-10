package personnages.creatures;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RankTest {
    @Test
    void ranksAreOrderedFromAlphaToOmega() {
        assertTrue(Rank.ALPHA.compareTo(Rank.BETA) < 0);
        assertEquals(-1, Rank.ALPHA.compareTo(Rank.BETA));
        assertTrue(Rank.OMEGA.compareTo(Rank.ALPHA) > 0);
    }

    @Test
    void adjacentRanksFollowTheDominanceOrder() {
        assertEquals(Rank.BETA, Rank.ALPHA.getLowerRank());
        assertEquals(Rank.ALPHA, Rank.BETA.getHigherRank());
        assertThrows(IllegalStateException.class, () -> Rank.ALPHA.getHigherRank());
        assertThrows(IllegalStateException.class, () -> Rank.OMEGA.getLowerRank());
    }

    @Test
    void everyRankHasItsGreekSymbolAndDisplaysIt() {
        String[] symbols = {
                "α", "β", "γ", "δ", "ε", "ζ", "η", "θ",
                "ι", "κ", "λ", "μ", "ν", "ξ", "ο", "π",
                "ρ", "σ", "τ", "υ", "φ", "χ", "ψ", "ω"
        };
        Rank[] ranks = Rank.values();

        assertEquals(symbols.length, ranks.length);
        for (int i = 0; i < ranks.length; i++) {
            assertEquals(symbols[i], ranks[i].getSymbol());
            assertEquals(symbols[i], ranks[i].toString());
        }
    }
}
