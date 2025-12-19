/**
 * Simulation 3: Large Field (150x120) - Default Size
 * This simulation demonstrates behavior in a spacious environment.
 * Very stable populations, long-term sustainability.
 * 
 * Task 10.41: Testing different field sizes
 */
public class Simulation3_Large
{
    public static void main(String[] args)
    {
        System.out.println("==========================================================");
        System.out.println("  SIMULATION 3: LARGE FIELD (120x80) - DEFAULT");
        System.out.println("==========================================================");
        System.out.println("Configuration:");
        System.out.println("  - Field Size: 120 x 80 (Default)");
        System.out.println("  - Fox Creation Probability: 2%");
        System.out.println("  - Rabbit Creation Probability: 8%");
        System.out.println("  - Expected Behavior: Very stable, long simulations");
        System.out.println("==========================================================\n");
        
        System.out.println("Initializing simulation...");
        Randomizer.reset(); // Task 10.31: Reset for repeatability
        
        Simulator sim = new Simulator(); // Uses default size
        
        System.out.println("Starting simulation...");
        System.out.println("Running for 2000 steps or until population dies out.\n");
        
        // Run the simulation
        sim.simulate(2000);
        
        System.out.println("\n==========================================================");
        System.out.println("  SIMULATION 3 COMPLETE");
        System.out.println("==========================================================");
        System.out.println("Observations for large field:");
        System.out.println("  - Most stable population dynamics");
        System.out.println("  - Populations can sustain for very long periods");
        System.out.println("  - Complex spatial patterns emerge");
        System.out.println("  - Predator-prey cycles are smooth and predictable");
        System.out.println("==========================================================");
    }
}
