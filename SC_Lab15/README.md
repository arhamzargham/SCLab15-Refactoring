# Foxes and Rabbits Simulation - Recording Instructions

## Overview
This project contains three separate simulations with different field sizes for recording purposes.

## How to Run Each Simulation

### **Simulation 1: Small Field (50x50)**
```bash
java Simulation1_Small
```
- **Duration**: Runs for 500 steps
- **Characteristics**: Fast dynamics, volatile populations
- **Best for**: Demonstrating rapid population changes

---

### **Simulation 2: Medium Field (100x100)**
```bash
java Simulation2_Medium
```
- **Duration**: Runs for 1000 steps
- **Characteristics**: Balanced predator-prey cycles
- **Best for**: Showing stable ecosystem dynamics

---

### **Simulation 3: Large Field (120x80)**
```bash
java Simulation3_Large
```
- **Duration**: Runs for 2000 steps
- **Characteristics**: Very stable, long-term patterns
- **Best for**: Demonstrating complex spatial patterns

---

## Recording Tips

1. **Start Recording** before running the command
2. **Run ONE simulation at a time** - each opens its own window
3. **Wait for completion** - the window will show the final state
4. **Close the window** before starting the next simulation
5. **Stop Recording** after the simulation completes

## What You'll See

Each simulation displays:
- **Top**: Current step number
- **Center**: Graphical field view
  - **Orange**: Rabbits (prey)
  - **Blue**: Foxes (predators)
  - **White**: Empty spaces
- **Bottom**: Population counts for each species

## Tasks Demonstrated

All simulations demonstrate the following abstraction techniques:

- ✓ **Task 10.31**: Randomizer with repeatable random sequences
- ✓ **Task 10.40**: PopulationGenerator for separation of concerns
- ✓ **Task 10.41**: Different field sizes (this is what you're recording!)
- ✓ **Task 10.42**: age field in Animal class
- ✓ **Task 10.43**: canBreed() method in Animal
- ✓ **Task 10.44**: incrementAge() method in Animal
- ✓ **Task 10.45**: breed() method in Animal
- ✓ **Task 10.46**: Actor class for simulation participants
- ✓ **Task 10.47**: Actor as interface (final design)

## Quick Start

```bash
# Compile everything (already done)
javac *.java

# Run Simulation 1 (record this)
java Simulation1_Small

# Run Simulation 2 (record this)
java Simulation2_Medium

# Run Simulation 3 (record this)
java Simulation3_Large
```

## Expected Observations

### Small Field (50x50)
- Populations may go extinct quickly
- Rapid oscillations between predator and prey
- Limited spatial distribution

### Medium Field (100x100)
- More stable population cycles
- Clear predator-prey lag patterns
- Better spatial separation

### Large Field (120x80)
- Very stable populations
- Smooth, predictable cycles
- Complex spatial patterns emerge
- Simulation can run for very long periods

---

**Note**: Each simulation uses `Randomizer.reset()` to ensure repeatable results for consistent recordings.
