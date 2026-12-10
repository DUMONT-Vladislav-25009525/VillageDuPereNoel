package village;

/**
 * Custom runtime exception for domain-specific simulation errors.
 */
public class SimulationException extends RuntimeException {
    /** Creates a new SimulationException instance. */
    public SimulationException(String message) {
        super(message);
    }

    /** Creates a new SimulationException instance. */
    public SimulationException(String message, Throwable cause) {
        super(message, cause);
    }
}
