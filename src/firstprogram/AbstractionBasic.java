abstract class Animal {
    // Abstract method (no implementation)
    public abstract void sound();

    // Concrete (non-abstract) method
    public void sleep() {
        System.out.println("This animal is sleeping.");
    }
}

// Derived class inheriting from Animal and providing implementation for the abstract method
class Dog extends Animal {
    @Override
    public void sound() {
        System.out.println("Dog barks");
    }
}

// Another derived class with a different implementation for the abstract method
class Cat extends Animal {
    @Override
    public void sound() {
        System.out.println("Cat meows");
    }
}

// Advanced abstraction with another level of inheritance
abstract class Bird extends Animal {
    // Adding more abstraction by leaving the flying method to be implemented by subclasses
    public abstract void fly();
}

class Sparrow extends Bird {
    @Override
    public void sound() {
        System.out.println("Sparrow chirps");
    }

    @Override
    public void fly() {
        System.out.println("Sparrow flies at a low altitude.");
    }
}

public class AbstractionBasic {public static void main(String[] args) {
    // Polymorphism: Animal reference holding Dog and Cat objects
    Animal dog = new Dog();
    Animal cat = new Cat();

    dog.sound(); // Output: Dog barks
    cat.sound(); // Output: Cat meows

    dog.sleep(); // Output: This animal is sleeping.

    // Using the Bird abstract class with a specific implementation
    Bird sparrow = new Sparrow();
    sparrow.sound(); // Output: Sparrow chirps
    sparrow.fly();   // Output: Sparrow flies at a low altitude.
}
}

