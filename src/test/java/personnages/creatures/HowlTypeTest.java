package personnages.creatures;

import org.junit.jupiter.api.Test;
import personnages.creatures.lycanthropes.HowlType;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HowlTypeTest {
    @Test
    void howlTypesUseEnglishNamesAndFrenchDisplayLabels() {
        assertEquals("Appartenance", HowlType.BELONGING.toString());
        assertEquals("Domination", HowlType.DOMINATION.toString());
        assertEquals("Soumission", HowlType.SUBMISSION.toString());
        assertEquals("Agressivité", HowlType.AGGRESSION.toString());
    }
}
