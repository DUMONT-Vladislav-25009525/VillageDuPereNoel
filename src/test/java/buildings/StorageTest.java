package buildings;

import buildings.types.Storage;
import org.junit.jupiter.api.Test;
import characters.Food;

import static org.junit.jupiter.api.Assertions.*;

class StorageTest {

    @Test
    void stockEstTypeLimiteEtPeutEtreRetire() {
        Storage reserve = new Storage();

        assertTrue(reserve.restock(Food.COOKIES, 60));
        assertTrue(reserve.restock(Food.CANDIES, 40));
        assertFalse(reserve.restock(Food.MARSHMALLOWS, 1));
        assertFalse(reserve.consumeFood(Food.MARSHMALLOWS, 1));
        assertTrue(reserve.consumeFood(Food.COOKIES, 60));
        assertTrue(reserve.consumeFood(Food.CANDIES, 40));
        assertFalse(reserve.consumeFood(Food.CANDIES, 1));
    }
}
