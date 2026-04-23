public class Main {
    public static void main(String[] args) {
        System.out.println("Vehicle System\n");

        Sedan mySedan = new Sedan("Toyota", "Camry", 2022, 500, true);

        System.out.println("Initial Sedan Information");
        mySedan.displayInfo();

        System.out.println("\nDemonstrating Method Overloading with accelerate()");

        // Same method name, different parameters = OVERLOADING
        System.out.println("\n1. accelerate() - no parameters:");
        mySedan.accelerate();

        System.out.println("\n2. accelerate(int extraSpeed):");
        mySedan.accelerate(35);

        System.out.println("\n3. accelerate(double factor):");
        mySedan.accelerate(2.5);

        System.out.println("\nDemonstrating Method Overriding");

        // Different classes, same method name, different behaviors = OVERRIDING
        Vehicle[] vehicles = {
                mySedan,
                new SportsCar("Ferrari", "F8 Tributo", 2023, 2.9, true),
                new Motorcycle("Harley-Davidson", "Street 750", 2021),
                new Bus("Volvo", "9700", 2020, 50)
        };

        System.out.println("\nAll vehicles accelerating (same call, different results):");
        for (Vehicle v : vehicles) {
            System.out.print(v.getClass().getSimpleName() + ": ");
            v.accelerate();
            System.out.println();
        }

        System.out.println("\nInterface Methods Demonstration");
        mySedan.honk();
        mySedan.turnLeft();
        mySedan.applyBrake();

        System.out.println("\n--- Final Status ---");
        mySedan.displayInfo();

    }
}