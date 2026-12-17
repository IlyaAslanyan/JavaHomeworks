interface Printable {
    void print();

    default void printTwice() {
        print();
        print();
    }
}

interface Named {
    String getName();
}

abstract class Document {
    private final String name;

    protected Document(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract int pageCount();
}

class Report extends Document implements Printable, Named {
    private final int pages;

    Report(String name, int pages) {
        super(name);
        this.pages = pages;
    }

    @Override
    public int pageCount() {
        return pages;
    }

    @Override
    public void print() {
        System.out.println(getName() + ": " + pageCount() + " pages");
    }
}

public class Main {
    /** Runs the example.
     * @param args unused
     */
    public static void main(String[] args) {
        Report report = new Report("Java OCA", 3);
        Printable printable = report;
        printable.printTwice();
    }
}
