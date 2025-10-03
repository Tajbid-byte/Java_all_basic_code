package firstprogram;
import java.util.Scanner;


public class practice1 {
    String name;
    int age;

    public void display(){
        System.out.println("Name :"+name);
        System.out.println("age :"+age);

    }

    public static void main(String[]args){

        Scanner sc =new Scanner(System.in);
        practice1 obj=new practice1();

        System.out.println("Enter your Name :");
        obj.name=sc.nextLine();
        System.out.println("Enter your age:");
        obj.age=sc.nextInt();

       obj.display();





    }
}
