import java.util.List;

/**
 * The Actor interface represents any entity that can act in the simulation.
 * This interface allows the simulator to remain decoupled from specific
 * animal types.
 * 
 * Task 10.47: Converted from abstract class to interface
 * 
 * @author David J. Barnes and Michael Kölling
 * @version 2016.02.29
 */
public interface Actor
{
    /**
     * Make this actor act - that is: make it do
     * whatever it wants/needs to do.
     * @param newActors A list to receive newly born actors.
     */
    void act(List<Actor> newActors);
    
    /**
     * Check whether the actor is alive or not.
     * @return true if the actor is still alive.
     */
    boolean isAlive();
}
