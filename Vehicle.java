public abstract class Vehicle {
    // Data fields
    protected String brand;
    protected String model;
    protected int year;
    protected double speed;
    protected double fuelLevel;
    
    // Constructor
    public Vehicle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.speed = 0;
        this.fuelLevel = 100;
    }
    
    // Abstract methods
    public abstract void accelerate();
    public abstract void stop();
    public abstract void gas();
    
    public void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
        System.out.println("Speed: " + speed + " km/h");
        System.out.println("Fuel Level: " + fuelLevel + "%");
    }
}