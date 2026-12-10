package village;

/**
 * Command pattern interface encapsulating a reversible Santa action.
 */
public interface SantaCommand {
    boolean execute();

    void undo();

    String getDescription();
}
