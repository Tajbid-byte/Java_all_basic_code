package firstprogram;

  class Animal1 {
    String name;
    int age;

    public Animal1(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void describe() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    public void sound() {
        System.out.println("Animal sound");
    }
}

class Dog extends Animal1 {
    String breed;

    public Dog(String name, int age, String breed) {
        super(name, age);
        this.breed = breed;
    }

    @Override
    public void sound() {
        System.out.println("Barking.....");
    }

    @Override
    public void describe() {
        System.out.println("Hello, I am a Dog. Name: " + name + ", Age: " + age + ", Breed: " + breed);
    }
}

class Cat extends Dog {
    public Cat(String name, int age,String breed) {
        super(name, age,breed);
    }

    @Override
    public void sound() {
        System.out.println("Meow meow.....");
    }

    @Override
    public void describe() {
        System.out.println("Hello, I am a Cat. Name: " + name + ", Age: " + age+",Breed:"+breed);
    }
}

public class InheritanceBasic {
    public static void main(String[] args) {
        Dog d = new Dog("Bunny", 3, "Kutta");
        Cat c = new Cat("Bilai",2,"Tajbid");

        d.describe();
        d.sound();

        c.describe();
        c.sound();
    }
}
