public interface Automobile {
    // Constants
    int MAX_SPEED = 200;
    int NUMBER_OF_WHEELS = 4;
    String FUEL_TYPE = "Gasoline";
    
    // Abstract methods
    void turnLeft();
    void turnRight();
    void honk();
    void applyBrake();
}