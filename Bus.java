public class Bus extends Vehicle {
    private int passengerCapacity;
    private int currentPassengers;
    
    public Bus(String brand, String model, int year, int passengerCapacity) {
        super(brand, model, year);
        this.passengerCapacity = passengerCapacity;
        this.currentPassengers = 0;
    }
    
    @Override
    public void accelerate() {
        if (fuelLevel > 0) {
            speed += 10; 
            fuelLevel -= 8;
            System.out.println("Bus Speed: " + speed + " km/h");
        } else {
            System.out.println("No fuel! Cannot accelerate.");
        }
    }
    
    @Override
    public void stop() {
        speed = 0;
        System.out.println("Bus has stopped.");
    }
    
    @Override
    public void gas() {
        if (fuelLevel < 100) {
            fuelLevel += 10;
             System.out.println("Fuel level:" + fuelLevel + "%");
        } 
        else {
            System.out.println("Tank is already full");
        }
    }
    
    public void loadPassengers(int count) {
        if (currentPassengers + count <= passengerCapacity) {
            currentPassengers += count;
            System.out.println(count + " passengers loaded. Total: " + currentPassengers);
        } else {
            System.out.println("Cannot load " + count + " passengers. Capacity exceeded!");
        }
    }
}