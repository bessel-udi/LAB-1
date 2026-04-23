public class Motorcycle extends Vehicle {
    
    public Motorcycle(String brand, String model, int year) {
        super(brand, model, year); 
    }
    
    @Override 
    public void accelerate() {
        if (fuelLevel > 0) {
            speed += 20;
            fuelLevel -= 5;
            System.out.println("Motorcycle Speed:" + speed + " km/h");
        } 
        else {
            System.out.println("No fuel! Cannot accelerate.");
        }
    }
    
    @Override
    public void stop() {
        speed = 0;
        System.out.println("Motorcycle has stopped.");
    }
    
    @Override
    public void gas() {
        if (fuelLevel < 100) {
            fuelLevel += 10;
            System.out.println("Fuel level: " + fuelLevel + "%");
        } else {
            System.out.println("Tank is already full!");
        }
    }
    
}