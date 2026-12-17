package system_desing;

/** A student identified by a fixed ID. */
public class Student {
    private final String name;
    private final int id;

    /**
     * Creates a student.
     * @param name student name
     * @param id student identifier
     */
    public Student(String name, int id) {
        this.name = name;
        this.id = id;
    }

    /** @return student name */
    public String getName() {
        return name;
    }

    /** @return student identifier */
    public int getId() {
        return id;
    }

    /**
     * Requests a place in a course.
     * @param course course to join
     * @return true if enrolled, false for a missing course, duplicate ID or full class
     */
    public boolean enroll(Course course) {
        return course != null && course.addStudent(this);
    }
}
