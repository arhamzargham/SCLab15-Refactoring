import java.util.List;
import java.util.Random;

/**
 * A class representing shared characteristics of animals.
 * 
 * Tasks implemented:
 * - 10.31: Uses shared random generator from Randomizer
 * - 10.42: Contains age field with accessor/mutator methods
 * - 10.43: Contains canBreed() method with abstract getBreedingAge()
 * - 10.44: Contains incrementAge() method with abstract getMaxAge()
 * - 10.45: Contains breed() method (moved from subclasses)
 * - 10.46/10.47: Implements Actor interface
 * 
 * @author David J. Barnes and Michael Kölling
 * @version 2016.02.29
 */
public abstract class Animal implements Actor
{
    // Whether the animal is alive or not.
    private boolean alive;
    // The animal's field.
    private Field field;
    // The animal's position in the field.
    private Location location;
    // The animal's age (Task 10.42)
    private int age;
    // A shared random number generator to control breeding.
    private static final Random rand = Randomizer.getRandom();
    
    /**
     * Create a new animal at location in field.
     * 
     * @param field The field currently occupied.
     * @param location The location within the field.
     */
    public Animal(Field field, Location location)
    {
        alive = true;
        this.field = field;
        setLocation(location);
        age = 0; // Task 10.42: Initialize age to zero
    }
    
    /**
     * Make this animal act - that is: make it do
     * whatever it wants/needs to do.
     * @param newAnimals A list to receive newly born animals.
     */
    abstract public void act(List<Actor> newAnimals);

    /**
     * Check whether the animal is alive or not.
     * @return true if the animal is still alive.
     */
    public boolean isAlive()
    {
        return alive;
    }

    /**
     * Indicate that the animal is no longer alive.
     * It is removed from the field.
     */
    protected void setDead()
    {
        alive = false;
        if(location != null) {
            field.clear(location);
            location = null;
            field = null;
        }
    }

    /**
     * Return the animal's location.
     * @return The animal's location.
     */
    protected Location getLocation()
    {
        return location;
    }
    
    /**
     * Place the animal at the new location in the given field.
     * @param newLocation The animal's new location.
     */
    protected void setLocation(Location newLocation)
    {
        if(location != null) {
            field.clear(location);
        }
        location = newLocation;
        field.place(this, newLocation);
    }
    
    /**
     * Return the animal's field.
     * @return The animal's field.
     */
    protected Field getField()
    {
        return field;
    }
    
    /**
     * Task 10.42: Return the animal's age.
     * @return The animal's age.
     */
    public int getAge()
    {
        return age;
    }
    
    /**
     * Task 10.42: Set the animal's age.
     * @param age The age to set.
     */
    public void setAge(int age)
    {
        this.age = age;
    }
    
    /**
     * Task 10.43: An animal can breed if it has reached the breeding age.
     * @return true if the animal can breed, false otherwise.
     */
    protected boolean canBreed()
    {
        return age >= getBreedingAge();
    }
    
    /**
     * Task 10.43: Return the breeding age of this animal.
     * @return The breeding age of this animal.
     */
    abstract protected int getBreedingAge();
    
    /**
     * Task 10.44: Increase the age.
     * This could result in the animal's death.
     */
    protected void incrementAge()
    {
        age++;
        if(age > getMaxAge()) {
            setDead();
        }
    }
    
    /**
     * Task 10.44: Return the maximum age of this animal.
     * @return The maximum age of this animal.
     */
    abstract protected int getMaxAge();
    
    /**
     * Task 10.45: Generate a number representing the number of births,
     * if it can breed.
     * @return The number of births (may be zero).
     */
    protected int breed()
    {
        int births = 0;
        if(canBreed() && rand.nextDouble() <= getBreedingProbability()) {
            births = rand.nextInt(getMaxLitterSize()) + 1;
        }
        return births;
    }
    
    /**
     * Return the maximal litter size of this animal.
     * @return The maximal litter size of this animal.
     */
    abstract protected int getMaxLitterSize();
    
    /**
     * Return the breeding probability of this animal.
     * @return The breeding probability of this animal.
     */
    abstract protected double getBreedingProbability();
}
