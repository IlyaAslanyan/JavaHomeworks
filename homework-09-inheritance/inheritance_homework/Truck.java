package inheritance_homework;

/** A car with an additional cargo capacity. */
public class Truck extends Car {
    private int capacity;

    /**
     * Creates a truck with zero capacity.
     * @param passengerCount at least two passengers
     * @param engineType one English letter
     * @throws IllegalArgumentException if the car arguments are invalid
     */
    public Truck(int passengerCount, char engineType) {
        this(passengerCount, engineType, 0);
    }

    /**
     * Initializes the car fields through the superclass constructor.
     * @param passengerCount at least two passengers
     * @param engineType one English letter
     * @param capacity initial cargo capacity
     * @throws IllegalArgumentException if the car arguments are invalid
     */
    public Truck(int passengerCount, char engineType, int capacity) {
        super(passengerCount, engineType);
        this.capacity = capacity;
    }

    /** @return current cargo capacity */
    public int getCapacity() {
        return capacity;
    }

    /** @param capacity new cargo capacity */
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }
}
