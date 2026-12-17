package system_desing;

/** A course with a limited number of seats and unique student IDs. */
public class Course {
    private final String courseName;
    private final int capacity;
    private final Student[] students;
    private int count;

    /**
     * Creates an empty course.
     * @param courseName course title
     * @param capacity maximum number of students
     * @throws IllegalArgumentException if capacity is negative
     */
    public Course(String courseName, int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException("Capacity cannot be negative");
        }
        this.courseName = courseName;
        this.capacity = capacity;
        students = new Student[capacity];
    }

    /**
     * Registers a student only if the ID is new in this course and a seat is free.
     * @param student applicant
     * @return true on success, false for null, duplicate ID or full course
     */
    boolean addStudent(Student student) {
        if (student == null || count == capacity) {
            return false;
        }
        for (int i = 0; i < count; i++) {
            if (students[i].getId() == student.getId()) {
                return false;
            }
        }
        students[count] = student;
        count++;
        return true;
    }

    /** Prints the course title, number of seats taken and enrolled students. */
    public void showStudents() {
        System.out.println(courseName + " (" + count + "/" + capacity + ")");
        for (int i = 0; i < count; i++) {
            System.out.println(students[i].getId() + " - " + students[i].getName());
        }
    }
}
