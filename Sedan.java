public class Sedan extends Vehicle implements Automobile {

    public Sedan(String brand, String model, int year, int trunkCapacity, boolean isAutomatic) {
        super(brand, model, year);
    }

    @Override
    public void accelerate() {
        if (fuelLevel > 0) {
            speed += 15;
            fuelLevel -= 6;
            System.out.println("Speed: " + speed + " km/h");
        } else {
            System.out.println("No fuel! Cannot accelerate.");
        }
    }

    public void accelerate(int extraSpeed) {
        if (fuelLevel > 0) {
            speed += extraSpeed;
            fuelLevel -= (extraSpeed / 5);
            System.out.println("Sedan accelerating by " + extraSpeed + " km/h. Speed: " + speed + " km/h");
        } else {
            System.out.println("No fuel! Cannot accelerate.");
        }
    }

    public void accelerate(double factor) {
        if (fuelLevel > 0) {
            speed = speed * factor;
            fuelLevel -= 10;
            System.out.println("Sedan accelerating with factor " + factor + ". Speed: " + speed + " km/h");
        } else {
            System.out.println("No fuel! Cannot accelerate.");
        }
    }

    @Override
    public void stop() {
        speed = 0;
        System.out.println("Sedan has stopped.");
    }

    @Override
    public void gas() {
        if (fuelLevel < 100) {
            fuelLevel += 15;
            if (fuelLevel > 100)
                fuelLevel = 100;
            System.out.println("Adding gas. Fuel level: " + fuelLevel + "%");
        }
    }

    @Override
    public void turnLeft() {
        System.out.println("Sedan turning left with signal on.");
    }

    @Override
    public void turnRight() {
        System.out.println("Sedan turning right with signal on.");
    }

    @Override
    public void honk() {
        System.out.println("Sedan honking: Beep Beep!");
    }

    @Override
    public void applyBrake() {
        speed -= 10;
        if (speed < 0)
            speed = 0;
        System.out.println("Brakes applied. Speed: " + speed + " km/h");
    }
}