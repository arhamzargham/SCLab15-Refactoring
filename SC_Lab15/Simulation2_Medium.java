/**
 * Simulation 2: Medium Field (100x100)
 * This simulation demonstrates balanced predator-prey dynamics.
 * More stable populations, moderate dynamics.
 * 
 * Task 10.41: Testing different field sizes
 */
public class Simulation2_Medium
{
    public static void main(String[] args)
    {
        System.out.println("==========================================================");
        System.out.println("  SIMULATION 2: MEDIUM FIELD (100x100)");
        System.out.println("==========================================================");
        System.out.println("Configuration:");
        System.out.println("  - Field Size: 100 x 100");
        System.out.println("  - Fox Creation Probability: 2%");
        System.out.println("  - Rabbit Creation Probability: 8%");
        System.out.println("  - Expected Behavior: Balanced dynamics, stable cycles");
        System.out.println("==========================================================\n");
        
        System.out.println("Initializing simulation...");
        Randomizer.reset(); // Task 10.31: Reset for repeatability
        
        Simulator sim = new Simulator(100, 100);
        
        System.out.println("Starting simulation...");
        System.out.println("Running for 1000 steps or until population dies out.\n");
        
        // Run the simulation
        sim.simulate(1000);
        
        System.out.println("\n==========================================================");
        System.out.println("  SIMULATION 2 COMPLETE");
        System.out.println("==========================================================");
        System.out.println("Observations for medium field:");
        System.out.println("  - More stable population dynamics");
        System.out.println("  - Clearer predator-prey cycles visible");
        System.out.println("  - Better spatial distribution of species");
        System.out.println("==========================================================");
    }
}
