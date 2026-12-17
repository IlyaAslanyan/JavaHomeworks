package inheritance_homework;

/** Demonstrates field hiding. */
public class SubClass extends SuperClass {
    protected String message = "Hello SubClass class";

    /** Prints the inherited and hidden field values on the same object. */
    public void showBothMessages() {
        System.out.println(super.message);
        System.out.println(this.message);
    }
}
