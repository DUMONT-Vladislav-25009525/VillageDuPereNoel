package village;

/**
 * Strategy pattern interface for automated Santa decision-making.
 */
public interface AutoPlayStrategy {
    SantaCommand chooseNextAction(Village village, Santa santa);

    String getName();
}
