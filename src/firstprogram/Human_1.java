package firstprogram;

public class Human_1 {
    void message() {
        System.out.println("I am the first one");
    }

    void display() {
        message();
    }

    public static void main(String[] args) {
        Human_1 H = new Human_1(); // No need for an outer instance
        H.display();
    }

    static class Human_2 extends Human_1 {
        @Override
        void message() {
            System.out.println("I am the second one");
        }
    }
    static class Human_3 extends Human_1{

        @Override
        void message() {
            super.message();
            System.out.println("I am the third one");
        }
    }
}
