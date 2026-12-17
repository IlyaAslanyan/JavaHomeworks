package system_desing;

/** Demonstrates all three OOP exercises. */
public class Main {
    /**
     * Builds two libraries, enrolls six students and prints employee details.
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {
        Book first = new Book("1984", "George Orwell", 4500);
        Book second = new Book("Pride and Prejudice", "Jane Austen", 5200);
        Book shared = new Book("The Little Prince", "Antoine de Saint-Exupery", 3500);
        Book fourth = new Book("The Hobbit", "J. R. R. Tolkien", 6200);
        Book fifth = new Book("The Old Man and the Sea", "Ernest Hemingway", 4200);

        Library central = new Library("Central Library");
        Library university = new Library("University Library");
        central.addBook(first);
        central.addBook(second);
        central.addBook(shared);
        university.addBook(shared);
        university.addBook(fourth);
        university.addBook(fifth);
        central.showBooks();
        university.showBooks();

        Student[] students = {
            new Student("Aram", 101),
            new Student("Ani", 102),
            new Student("Davit", 103),
            new Student("Mariam", 104),
            new Student("Hayk", 105),
            new Student("Nare", 106)
        };
        Course java = new Course("Java", 8);
        Course math = new Course("Mathematics", 6);
        for (Student student : students) {
            student.enroll(java);
            student.enroll(math);
        }
        // Java still has two free seats, but ID 101 is already enrolled.
        System.out.println("Duplicate enrollment accepted: " + students[0].enroll(java));
        java.showStudents();
        math.showStudents();

        Employee developer = new Employee("Lilit", 350000);
        Employee trainee = new Employee("Vahan");
        developer.printInfo();
        trainee.printInfo();
    }
}
