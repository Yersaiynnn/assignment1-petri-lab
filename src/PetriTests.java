public class PetriTests {

    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args) {

        // NORMAL CASES
        System.out.println("NORMAL CASES");

        Microbe m1 = new Microbe("Bob", "E.coli", 50, 1.0);

        check("Constructor stores valid energy",
                m1.getEnergy() == 50);

        check("Eating increases energy",
                m1.eat(20) && m1.getEnergy() == 70);

        m1.live();

        check("Living consumes energy",
                m1.getEnergy() == 67);

        Microbe parent = new Microbe("Parent", "E.coli", 90, 1.0);
        Microbe daughter = parent.divide();

        check("Division creates a daughter",
                daughter != null
                && parent.getEnergy() == 45
                && daughter.getEnergy() == 45
                && daughter.getGeneration() == 2);


        // BOUNDARY CASES
        System.out.println();
        System.out.println("BOUNDARY CASES");

        Microbe full = new Microbe("Full", "E.coli", 100, 1.0);

        full.eat(10);

        check("Energy cannot exceed 100",
                full.getEnergy() == 100);

        Microbe zero = new Microbe("Zero", "E.coli", 0, 1.0);

        check("Zero energy is valid in constructor",
                zero.getEnergy() == 0 && zero.isAlive());

        zero.live();

        check("Microbe dies at zero energy",
                !zero.isAlive());

        Microbe boundary = new Microbe("Boundary", "E.coli", 80, 1.0);

        check("Division is possible at energy 80",
                boundary.canDivide());

        PetriDish smallDish = new PetriDish("Small", 1);

        smallDish.add(m1);

        check("Full dish rejects new microbes",
                !smallDish.add(parent));


        // INVALID CASES
        System.out.println();
        System.out.println("INVALID CASES");

        Microbe invalid = new Microbe("", null, 500, -3);

        check("Invalid constructor values replaced",
                invalid.getName().equals("microbe")
                && invalid.getSpecies().equals("unknown")
                && invalid.getEnergy() == 50
                && invalid.getSize() == 1.0);

        check("Invalid food rejected",
                !invalid.eat(-10)
                && invalid.getEnergy() == 50);

        check("NaN size rejected",
                !invalid.setSize(Double.NaN));

        check("Null microbe rejected",
                !smallDish.add(null));

        check("Invalid index returns null",
                smallDish.get(-1) == null);

        PetriDish invalidDish = new PetriDish("", 500);

        check("Invalid dish values replaced",
                invalidDish.getLabel().equals("dish")
                && invalidDish.getCapacity() == 10);


        // FINAL RESULTS
        System.out.println();
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}