package firstprogram;

class A{
    public void meth2(){

        System.out.println("I am method 2 of class A");

    }
}
class B extends A{
    @Override
    public void meth2(){

        System.out.println("I am method 2 of class B");

    }

}
public class method_overriding {
    public static void main(String[] args) {

        A a = new A();
        a.meth2();

        B b = new B();
        b.meth2();

    }
}