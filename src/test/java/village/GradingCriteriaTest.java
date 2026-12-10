package village;

import org.junit.jupiter.api.Test;
import characters.Creature;
import characters.Humanoid;
import characters.Npc;

import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

class GradingCriteriaTest {

    @Test
    void personnageHierarchyIsSealedToHumanoideAndCreature() {
        assertTrue(Npc.class.isSealed());
        Class<?>[] permitted = Npc.class.getPermittedSubclasses();
        assertNotNull(permitted);
        assertEquals(2, permitted.length);
        assertTrue(permitted[0] == Humanoid.class || permitted[1] == Humanoid.class);
        assertTrue(permitted[0] == Creature.class || permitted[1] == Creature.class);
    }

    @Test
    void genericRegistryUsesLinkedHashSetAndExplicitIteratorRemoval() {
        SimulationRegistry<String> registry = new SimulationRegistry<>();
        assertTrue(registry.register("Atelier"));
        assertFalse(registry.register("Atelier"));
        assertTrue(registry.register("Confiserie"));
        assertTrue(registry.register("Enclos"));
        assertEquals(3, registry.size());

        Iterator<String> it = registry.iterator();
        assertTrue(it.hasNext());
        assertEquals("Atelier", it.next());

        int removed = registry.removeMatching(name -> name.startsWith("C"));
        assertEquals(1, removed);
        assertFalse(registry.contains("Confiserie"));
        assertThrows(SimulationException.class, () -> registry.register(null));
    }

    @Test
    void villageClockThreadTicksAndStopsCleanly() throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(1);
        VillageClockThread clock = new VillageClockThread(15, latch::countDown);
        assertTrue(clock.isDaemon());

        clock.start();
        assertTrue(latch.await(1, TimeUnit.SECONDS));
        clock.stopClock();
        clock.join(500);

        assertFalse(clock.isRunning());
        assertThrows(SimulationException.class, () -> new VillageClockThread(0, () -> {}));
    }
}
