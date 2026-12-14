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
    


}