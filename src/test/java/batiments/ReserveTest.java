package batiments;

import batiments.types.Reserve;
import org.junit.jupiter.api.Test;
import personnages.Nourriture;

import static org.junit.jupiter.api.Assertions.*;

class ReserveTest {

    @Test
    void stockEstTypeLimiteEtPeutEtreRetire() {
        Reserve reserve = new Reserve();

        assertTrue(reserve.reapprovisionner(Nourriture.BISCUITS, 60));
        assertTrue(reserve.reapprovisionner(Nourriture.BONBONS, 40));
        assertFalse(reserve.reapprovisionner(Nourriture.GUIMAUVES, 1));
        assertFalse(reserve.retirerNourriture(Nourriture.GUIMAUVES, 1));
        assertTrue(reserve.retirerNourriture(Nourriture.BISCUITS, 60));
        assertTrue(reserve.retirerNourriture(Nourriture.BONBONS, 40));
        assertFalse(reserve.retirerNourriture(Nourriture.BONBONS, 1));
    }
}
