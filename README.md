# Petri Lab: Grow Your First Colony

## 1. Project Description

Petri Lab is a Java simulation of a microbial colony.
Microbes consume energy, eat food, reproduce and die.
The PetriDish class stores microbes in an array and manages
the simulation one tick at a time.
The program also calculates colony statistics and validates
incorrect input.

## 2. Compilation and Execution

Requirements: Java 17 or newer.

Compile:

```bash
javac -d out src/*.java
```

Run the simulation:

```bash
java -cp out Main
```

Run the tests:

```bash
java -cp out PetriTests
```

## 3. Screenshots

### Simulation

![Simulation](docs/screenshots/simulation1.png)

![Simulation](docs/screenshots/simulation2.png)

### Final Results

![Final Results](docs/screenshots/final-results.png)

### Tests

![Tests](docs/screenshots/tests.png)

### UML Class Diagram

![Class Diagram](docs/classes.png)

## 4. Design Explanation

### Why are there no setters for species, energy and generation?

Species should not change after the microbe is created.
Energy is controlled through eat(), live() and divide()
to keep it within the valid range.
Generation is controlled by the constructor and divide().

### Why does tick() save the value of count in before?

The before variable stores the number of microbes that existed
at the beginning of the tick.
When new microbes are added, count increases, but before
stays the same.
This ensures that newborn microbes are processed only
from the next tick.

### Bug and Solution

I had bugs related to commits and their implementation.
It's also worth noting that the Java code itself was complex,
which caused bugs with the output of solution.
But those were problems on my end. 

## 5. AI Usage

ChatGPT was used to help with code implementation,
understanding the assignment requirements, Git commands,
test cases and project documentation.