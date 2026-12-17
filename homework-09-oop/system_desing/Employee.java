package system_desing;

/** An employee whose salary defaults to zero. */
public class Employee {
    private final String name;
    private final double salary;

    /**
     * Creates an employee with a specified salary.
     * @param name employee name
     * @param salary salary in AMD
     */
    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    /** @param name name of the employee with an initial salary of zero */
    public Employee(String name) {
        this(name, 0.0);
    }

    /** Prints the employee name and salary in AMD. */
    public void printInfo() {
        System.out.println(name + " - " + salary + " AMD");
    }
}
