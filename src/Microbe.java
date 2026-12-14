public class Microbe {

    // Fields
    private String name;
    private final String species;
    private int energy;
    private double size;
    private int generation;
    private boolean alive;

    // Main constructor
    public Microbe(String name, String species, int energy, double size) {

        if (name == null || name.isBlank()) {
            this.name = "microbe";
        } else {
            this.name = name;
        }

        if (species == null || species.isBlank()) {
            this.species = "unknown";
        } else {
            this.species = species;
        }

        if (energy >= 0 && energy <= 100) {
            this.energy = energy;
        } else {
            this.energy = 50;
        }

        if (size >= 0.5 && size <= 10.0) {
            this.size = size;
        } else {
            this.size = 1.0;
        }

        this.generation = 1;
        this.alive = true;
    }

    // Second constructor with default values
    public Microbe(String name, String species) {
        this(name, species, 50, 1.0);
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getSpecies() {
        return species;
    }

    public int getEnergy() {
        return energy;
    }

    public double getSize() {
        return size;
    }

    public int getGeneration() {
        return generation;
    }

    public boolean isAlive() {
        return alive;
    }

    // Setters
    public boolean setName(String name) {
        if (name == null || name.isBlank()) {
            return false;
        }

        this.name = name;
        return true;
    }

    public boolean setSize(double size) {
        if (size >= 0.5 && size <= 10.0) {
            this.size = size;
            return true;
        }

        return false;
    }
}