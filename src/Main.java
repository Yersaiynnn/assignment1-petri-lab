public class Main {

    public static void main(String[] args) {

        PetriDish dish = new PetriDish("Dish A", 12);

        // Create five microbes
        Microbe m1 = new Microbe("Yersaiyn", "E.coli", 95, 1.0);
        Microbe m2 = new Microbe("Bob", "E.coli", 85, 1.5);
        Microbe m3 = new Microbe("Tiny", "B.subtilis", 70, 0.5);
        Microbe m4 = new Microbe("Big", "B.subtilis", 30, 5.0);
        Microbe m5 = new Microbe("Max", "E.coli", 60, 2.0);

        // Add microbes to the dish
        dish.add(m1);
        dish.add(m2);
        dish.add(m3);
        dish.add(m4);
        dish.add(m5);

        // Test invalid constructor values
        Microbe invalid = new Microbe("", "E.coli", 500, -3);

        System.out.println("Invalid input -> " + invalid);

        // Initial state
        dish.printReport();

        // Run eight simulation ticks
        for (int i = 1; i <= 8; i++) {

            // Feed microbes during the first three ticks
            if (i <= 3) {
                dish.feedAll(10);
            }

            int daughters = dish.tick();

            System.out.println();
            System.out.println("Daughters added: " + daughters);

            dish.printReport();

            int removed = dish.removeDead();

            System.out.println("Dead microbes removed: " + removed);
        }

        // Final results
        System.out.println();
        System.out.println("FINAL RESULTS");

        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());

        System.out.printf(
            "Average energy: %.1f%n",
            dish.averageEnergy()
        );
    }
}