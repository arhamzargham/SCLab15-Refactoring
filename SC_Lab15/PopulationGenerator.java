import java.awt.Color;
import java.util.Random;

/**
 * A class responsible for generating the initial population of animals.
 * This class is coupled to the concrete animal classes (Fox and Rabbit),
 * making it easier for maintenance programmers to find places where
 * changes are necessary when the application is extended.
 * 
 * Task 10.40: Separated from Simulator to improve decoupling
 * 
 * @author David J. Barnes and Michael Kölling
 * @version 2016.02.29
 */
public class PopulationGenerator
{
    // The probability that a fox will be created in any given grid position.
    private static final double FOX_CREATION_PROBABILITY = 0.02;
    // The probability that a rabbit will be created in any given grid position.
    private static final double RABBIT_CREATION_PROBABILITY = 0.08;    
    
    // Colors for different animal types
    private static final Color FOX_COLOR = Color.BLUE;
    private static final Color RABBIT_COLOR = Color.ORANGE;
    
    private Random rand;
    
    /**
     * Create a new PopulationGenerator.
     */
    public PopulationGenerator()
    {
        rand = Randomizer.getRandom();
    }
    
    /**
     * Randomly populate the field with foxes and rabbits.
     * @param field The field to populate.
     * @param actors The list to add created actors to.
     */
    public void populate(Field field, java.util.List<Actor> actors)
    {
        field.clear();
        for(int row = 0; row < field.getDepth(); row++) {
            for(int col = 0; col < field.getWidth(); col++) {
                if(rand.nextDouble() <= FOX_CREATION_PROBABILITY) {
                    Location location = new Location(row, col);
                    Fox fox = new Fox(true, field, location);
                    actors.add(fox);
                }
                else if(rand.nextDouble() <= RABBIT_CREATION_PROBABILITY) {
                    Location location = new Location(row, col);
                    Rabbit rabbit = new Rabbit(true, field, location);
                    actors.add(rabbit);
                }
                // else leave the location empty.
            }
        }
    }
    
    /**
     * Set up the colors for different animal types in the view.
     * Task 10.40: Colors are defined here rather than in Simulator
     * @param view The simulator view to set colors for.
     */
    public void setupColors(SimulatorView view)
    {
        view.setColor(Rabbit.class, RABBIT_COLOR);
        view.setColor(Fox.class, FOX_COLOR);
    }
}
