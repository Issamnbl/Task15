// Abstract class
abstract class abstractClass {
    abstract void abstractMethod();  // Abstract method

    void concreteMethod() {  // Concrete method
        System.out.println("This is a concrete method.");
    }
}

// Class B extends abstractClass and implements abstractMethod
class B extends abstractClass {
    void abstractMethod() {
        System.out.println("B's implementation of abstractMethod.");
    }
}

// Class C extends abstractClass and implements abstractMethod
class C extends abstractClass {
    void abstractMethod() {
        System.out.println("C's implementation of abstractMethod.");
    }
}

// Main class
public class Task14 {
    public static void main(String args[]) {
        B b = new B();
        b.abstractMethod();    // Calls B's version
        b.concreteMethod();    // Calls inherited concrete method

        C c = new C();
        c.abstractMethod();    // Calls C's version
        c.concreteMethod();    // Calls inherited concrete method
    }
}

