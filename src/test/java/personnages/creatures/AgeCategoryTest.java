package personnages.creatures;

import org.junit.jupiter.api.Test;
import personnages.Sexe;
import personnages.creatures.lycanthropes.AgeCategory;
import personnages.creatures.lycanthropes.Lycanthrope;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AgeCategoryTest {
    @Test
    void ageThresholdsAreInclusiveAtCategoryBoundaries() {
        assertEquals(AgeCategory.YOUNG, AgeCategory.fromAge(0));
        assertEquals(AgeCategory.YOUNG, AgeCategory.fromAge(17));
        assertEquals(AgeCategory.ADULT, AgeCategory.fromAge(18));
        assertEquals(AgeCategory.ADULT, AgeCategory.fromAge(59));
        assertEquals(AgeCategory.OLD, AgeCategory.fromAge(60));
        assertEquals(AgeCategory.OLD, AgeCategory.fromAge(1000));
    }

    @Test
    void negativeAgeIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> AgeCategory.fromAge(-1));
    }

    @Test
    void lycanthropeCategoryTracksItsAge() {
        Lycanthrope lycanthrope = new Lycanthrope(
                "Loup", Sexe.FEMME, 17, 0, 0, 0, false);

        assertEquals(AgeCategory.YOUNG, lycanthrope.getAgeCategory());
        lycanthrope.setAge(18);
        assertEquals(AgeCategory.ADULT, lycanthrope.getAgeCategory());
    }

}
