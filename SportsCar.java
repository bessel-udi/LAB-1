public class SportsCar extends Vehicle implements Automobile {
    private boolean hasTurbo;

    public SportsCar(String brand, String model, int year, double zeroToSixty, boolean hasTurbo) {
        super(brand, model, year);
        this.hasTurbo = hasTurbo;
    }

    @Override
    public void accelerate() {
        if (fuelLevel > 0) {
            speed += 30;
            fuelLevel -= 12;
            System.out.println("Speed: " + speed + " km/h");
            if (hasTurbo) {
                System.out.println("Turbo engaged!");
            }
        } else {
            System.out.println("No fuel! Cannot accelerate.");
        }
    }

    @Override
    public void stop() {
        speed = 0;
        System.out.println("SportsCar stopped with racing brakes.");
    }

    @Override
    public void gas() {
        if (fuelLevel < 100) {
            fuelLevel = 100;
            System.out.println("Premium fuel added to SportsCar!");
        }
    }

    @Override
    public void turnLeft() {
        System.out.println("SportsCar making sharp left turn.");
    }

    @Override
    public void turnRight() {
        System.out.println("SportsCar making sharp right turn.");
    }

    @Override
    public void honk() {
        System.out.println("SportsCar honking: BEEP BEEP!");
    }

    @Override
    public void applyBrake() {
        speed -= 25;
        if (speed < 0)
            speed = 0;
        System.out.println("Performance brakes applied. Speed: " + speed + " km/h");
    }
}