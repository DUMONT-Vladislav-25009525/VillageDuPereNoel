package village;

/**
 * Strategy pattern interface for automated Santa decision-making.
 */
public interface AutoPlayStrategy {
    SantaCommand chooseNextAction(Village village, PereNoel santa);

    String getName();
}
