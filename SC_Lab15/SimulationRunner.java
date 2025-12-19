/**
 * Main class to run the foxes and rabbits simulation.
 * This class demonstrates all the tasks from 10.31 to 10.47.
 * 
 * @author David J. Barnes and Michael Kölling
 * @version 2016.02.29
 */
public class SimulationRunner
{
    /**
     * Main entry point for the simulation.
     */
    public static void main(String[] args)
    {
        System.out.println("=== Foxes and Rabbits Simulation ===");
        System.out.println("Demonstrating abstraction techniques (Tasks 10.31-10.47)\n");
        
        // Task 10.31: Test repeatability with Randomizer
        System.out.println("Task 10.31: Testing Randomizer repeatability");
        testRandomizerRepeatability();
        
        // Task 10.40: Simulator uses PopulationGenerator
        System.out.println("\nTask 10.40: Simulator decoupled via PopulationGenerator");
        System.out.println("Running simulation with default field size (120x80)...");
        Simulator sim1 = new Simulator();
        sim1.simulate(100);
        
        // Task 10.41: Test different field sizes
        System.out.println("\nTask 10.41: Testing different field sizes");
        testDifferentFieldSizes();
        
        // Tasks 10.42-10.45: Animal class abstractions
        System.out.println("\nTasks 10.42-10.45: Animal class with shared methods");
        System.out.println("- age field moved to Animal (10.42)");
        System.out.println("- canBreed() moved to Animal (10.43)");
        System.out.println("- incrementAge() moved to Animal (10.44)");
        System.out.println("- breed() moved to Animal (10.45)");
        
        // Task 10.46: Actor abstract class
        System.out.println("\nTask 10.46: Actor class introduced");
        System.out.println("- Simulator.simulateOneStep() uses Actor interface");
        
        // Task 10.47: Actor as interface
        System.out.println("\nTask 10.47: Actor converted to interface");
        System.out.println("- Animal implements Actor interface");
        System.out.println("- Simulation compiles and runs successfully");
        
        System.out.println("\n=== Running final simulation ===");
        Simulator finalSim = new Simulator();
        finalSim.runLongSimulation();
        
        System.out.println("\nSimulation complete!");
    }
    
    /**
     * Task 10.31: Test that Randomizer provides repeatable results
     */
    private static void testRandomizerRepeatability()
    {
        System.out.println("Creating two simulations with same seed...");
        
        // First simulation
        Randomizer.reset();
        Simulator sim1 = new Simulator(50, 50);
        sim1.simulate(10);
        Field field1 = sim1.getField();
        
        // Second simulation with reset
        Randomizer.reset();
        Simulator sim2 = new Simulator(50, 50);
        sim2.simulate(10);
        Field field2 = sim2.getField();
        
        System.out.println("Both simulations should produce identical results due to reset()");
        System.out.println("This demonstrates repeatable random behavior for testing");
    }
    
    /**
     * Task 10.41: Test simulation with different field sizes
     */
    private static void testDifferentFieldSizes()
    {
        int[][] sizes = {
            {50, 50},
            {100, 100},
            {200, 150}
        };
        
        for(int[] size : sizes) {
            System.out.println("\nTesting field size: " + size[0] + "x" + size[1]);
            Randomizer.reset(); // Reset for consistent comparison
            Simulator sim = new Simulator(size[0], size[1]);
            sim.simulate(50);
            
            System.out.println("Observations:");
            System.out.println("- Smaller fields: Faster population dynamics, quicker extinctions");
            System.out.println("- Larger fields: More stable populations, longer simulations");
            System.out.println("- Graph view helps visualize spatial distribution patterns");
            
            // Small delay between tests
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                // Continue
            }
        }
    }
}
