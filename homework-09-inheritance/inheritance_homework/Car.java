package inheritance_homework;

/** A car with at least two seats and a single-letter engine code. */
public class Car {
    private int passengerCount;
    private char engineType;

    /**
     * Creates a car using the same checks as later updates.
     * @param passengerCount number of passengers, at least two
     * @param engineType one English letter
     * @throws IllegalArgumentException if either argument is invalid
     */
    public Car(int passengerCount, char engineType) {
        setPassengerCount(passengerCount);
        setEngineType(engineType);
    }

    /** @return the current passenger count */
    public int getPassengerCount() {
        return passengerCount;
    }

    /**
     * Updates the passenger count.
     * @param passengerCount new count
     * @throws IllegalArgumentException if the count is below two
     */
    public final void setPassengerCount(int passengerCount) {
        if (passengerCount < 2) {
            throw new IllegalArgumentException("Passenger count must be at least 2");
        }
        this.passengerCount = passengerCount;
    }

    /** @return the engine code with its original case */
    public char getEngineType() {
        return engineType;
    }

    /**
     * Updates the engine code.
     * @param engineType new code
     * @throws IllegalArgumentException if the code is outside A-Z and a-z
     */
    public final void setEngineType(char engineType) {
        boolean lower = engineType >= 'a' && engineType <= 'z';
        boolean upper = engineType >= 'A' && engineType <= 'Z';
        if (!lower && !upper) {
            throw new IllegalArgumentException("Engine type must be A-Z or a-z");
        }
        this.engineType = engineType;
    }
}
