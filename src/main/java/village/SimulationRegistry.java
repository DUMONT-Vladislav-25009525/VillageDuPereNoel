package village;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.function.Predicate;

/**
 * Generic registry backed by a LinkedHashSet and supporting explicit Iterator removal.
 *
 * @param <T> type of elements stored in the registry
 */
public class SimulationRegistry<T> implements Iterable<T> {
    private final Set<T> elements = new LinkedHashSet<>();

    /** Executes register. */
    public boolean register(T element) {
        if (element == null) {
            throw new SimulationException("Element cannot be null");
        }
        return elements.add(element);
    }

    /** Executes unregister. */
    public boolean unregister(T element) {
        return elements.remove(element);
    }

    /** Executes contains. */
    public boolean contains(T element) {
        return elements.contains(element);
    }

    /** Executes size. */
    public int size() {
        return elements.size();
    }

    /**
     * Removes all elements matching the predicate using an explicit Iterator.
     */
    public int removeMatching(Predicate<T> predicate) {
        if (predicate == null) {
            throw new SimulationException("Predicate cannot be null");
        }
        int removed = 0;
        Iterator<T> iterator = elements.iterator();
        while (iterator.hasNext()) {
            T item = iterator.next();
            if (predicate.test(item)) {
                iterator.remove();
                removed++;
            }
        }
        return removed;
    }

    @Override
    /** Executes iterator. */
    public Iterator<T> iterator() {
        return Collections.unmodifiableSet(elements).iterator();
    }
}
