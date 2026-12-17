package inheritance_homework;

/** Runs the three inheritance exercises. */
public class Main {
    /**
     * Uses a single object for each pair of greetings, then demonstrates Truck.
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {
        // 1. Method overriding
        Child child = new Child();
        child.showBothMessages();

        // 2. Field hiding
        SubClass sub = new SubClass();
        sub.showBothMessages();

        // 3. Constructor chaining and inherited accessors
        Truck truck = new Truck(2, 'D');
        System.out.println("Default capacity: " + truck.getCapacity());
        truck.setPassengerCount(3);
        truck.setEngineType('d');
        truck.setCapacity(1500);
        System.out.println("Passengers: " + truck.getPassengerCount());
        System.out.println("Engine type: " + truck.getEngineType());
        System.out.println("Capacity: " + truck.getCapacity());
    }
}
