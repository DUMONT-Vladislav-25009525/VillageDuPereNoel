package village;

/**
 * Observer notified whenever the village state changes.
 */
@FunctionalInterface
public interface VillageObserver {
    void onVillageUpdated(Village village);
}
