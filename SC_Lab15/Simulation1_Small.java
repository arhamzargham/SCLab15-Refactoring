/**
 * Simulation 1: Small Field (50x50)
 * This simulation demonstrates behavior in a constrained environment.
 * Faster dynamics, quicker population changes.
 * 
 * Task 10.41: Testing different field sizes
 */
public class Simulation1_Small
{
    public static void main(String[] args)
    {
        System.out.println("==========================================================");
        System.out.println("  SIMULATION 1: SMALL FIELD (50x50)");
        System.out.println("==========================================================");
        System.out.println("Configuration:");
        System.out.println("  - Field Size: 50 x 50");
        System.out.println("  - Fox Creation Probability: 2%");
        System.out.println("  - Rabbit Creation Probability: 8%");
        System.out.println("  - Expected Behavior: Fast dynamics, quick extinctions");
        System.out.println("==========================================================\n");
        
        System.out.println("Initializing simulation...");
        Randomizer.reset(); // Task 10.31: Reset for repeatability
        
        Simulator sim = new Simulator(50, 50);
        
        System.out.println("Starting simulation...");
        System.out.println("Running for 500 steps or until population dies out.\n");
        
        // Run the simulation
        sim.simulate(500);
        
        System.out.println("\n==========================================================");
        System.out.println("  SIMULATION 1 COMPLETE");
        System.out.println("==========================================================");
        System.out.println("Observations for small field:");
        System.out.println("  - Populations fluctuate rapidly");
        System.out.println("  - Higher risk of extinction due to limited space");
        System.out.println("  - Predator-prey cycles are more volatile");
        System.out.println("==========================================================");
    }
}
