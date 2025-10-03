package firstprogram;
// Define the interface
interface Animal {
    // abstract method (no implementation)
    void sound();

    // By default, all methods in an interface are public and abstract
    void eat();

    // Default method in interface (has implementation)
    default void sleep() {
        System.out.println("This animal sleeps");
    }
}

// Implementing the interface in the Dog class
class Dog1 implements Animal {
    // Provide implementation for sound method
    public void sound() {
        System.out.println("The dog barks");
    }

    // Provide implementation for eat method
    public void eat() {
        System.out.println("The dog eats bones");
    }
}

// Implementing the interface in the Cat class
class Cat1 implements Animal {
    // Provide implementation for sound method
    public void sound() {
        System.out.println("The cat meows");
    }

    // Provide implementation for eat method
    public void eat() {
        System.out.println("The cat eats fish");
    }
}

// Main class
public class InterfaceBasic {
    public static void main(String[] args) {
        // Creating objects of Dog and Cat
        Animal myDog = new Dog1();
        Animal myCat = new Cat1();

        // Calling interface methods
        myDog.sound(); // The dog barks
        myDog.eat();   // The dog eats bones
        myDog.sleep(); // This animal sleeps (default method in interface)

        myCat.sound(); // The cat meows
        myCat.eat();   // The cat eats fish
        myCat.sleep(); // This animal sleeps (default method in interface)
    }
}
