package inheritance_homework;

/** Demonstrates method overriding. */
public class Child extends Parent {
    /** Prints the child greeting. */
    @Override
    public void showMessage() {
        System.out.println("Hello Child class");
    }

    /** Calls both implementations on this object. */
    public void showBothMessages() {
        super.showMessage();
        showMessage();
    }
}
