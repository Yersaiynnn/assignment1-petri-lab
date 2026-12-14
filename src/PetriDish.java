public class PetriDish {

    // Fields
    private final String label;
    private final Microbe[] slots;
    private int count;
    private int tickNumber;

    // Constructor
    public PetriDish(String label, int capacity) {
        if (label == null || label.isBlank()) {
            this.label = "dish";
        } else {
            this.label = label;
        }

        if (capacity >= 1 && capacity <= 100) {
            slots = new Microbe[capacity];
        } else {
            slots = new Microbe[10];
        }

        count = 0;
        tickNumber = 0;
    }

    // Getters
    public String getLabel() {
        return label;
    }

    public int getCount() {
        return count;
    }

    public int getTickNumber() {
        return tickNumber;
    }

    public int getCapacity() {
        return slots.length;
    }

    // Adds a microbe to the dish
    public boolean add(Microbe m) {
        if (m == null || count == slots.length) {
            return false;
        }

        slots[count] = m;
        count++;

        return true;
    }

    // Returns a microbe by index
    public Microbe get(int index) {
        if (index >= 0 && index < count) {
            return slots[index];
        }

        return null;
    }

    // Feeds every microbe in the dish
    public void feedAll(int portion) {
        for (int i = 0; i < count; i++) {
            slots[i].eat(portion);
        }
    }

    // Advances the simulation by one tick
    public int tick() {
        tickNumber++;

        int before = count;
        int added = 0;

        for (int i = 0; i < before; i++) {
            slots[i].live();
        }

        for (int i = 0; i < before; i++) {
            Microbe daughter = slots[i].divide();

            if (daughter != null) {
                if (add(daughter)) {
                    added++;
                }
            }
        }

        return added;
    }

    // Counts living microbes
    public int countAlive() {
        int aliveCount = 0;

        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                aliveCount++;
            }
        }

        return aliveCount;
    }

    // Finds the strongest living microbe
    public Microbe strongest() {
        Microbe best = null;

        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                if (best == null ||
                    slots[i].getEnergy() > best.getEnergy()) {

                    best = slots[i];
                }
            }
        }

        return best;
    }

    // Calculates average energy
    public double averageEnergy() {
        int totalEnergy = 0;
        int aliveCount = 0;

        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                totalEnergy += slots[i].getEnergy();
                aliveCount++;
            }
        }

        if (aliveCount == 0) {
            return 0.0;
        }

        return (double) totalEnergy / aliveCount;
    }

    // Removes dead microbes
    public int removeDead() {
        int oldCount = count;
        int newCount = 0;

        for (int i = 0; i < oldCount; i++) {
            if (slots[i].isAlive()) {
                slots[newCount] = slots[i];
                newCount++;
            }
        }

        for (int i = newCount; i < oldCount; i++) {
            slots[i] = null;
        }

        count = newCount;

        return oldCount - newCount;
    }

    // Prints the current state of the dish
    public void printReport() {
        System.out.println(
            "--- " + label
            + " | tick " + tickNumber
            + " | " + countAlive() + " alive"
            + " / " + count
            + " in dish (capacity " + getCapacity() + ") ---"
        );

        for (int i = 0; i < count; i++) {
            System.out.println(slots[i]);
        }
    }

    // Returns a short summary of the dish
    public String toString() {
        return String.format(
            "%s: %d/%d microbes, %d alive, avg energy %.1f",
            label,
            count,
            getCapacity(),
            countAlive(),
            averageEnergy()
        );
    }

    














}