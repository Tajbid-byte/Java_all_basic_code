package firstprogram;
import java.util.Scanner;
class employee{
    int id;
    String name;

    public void printDetails(){

        System.out.println("My name is "+name);
        System.out.println("My id is"+id);

    }
}

public class custom_class {
public static void main(String[]args){

    employee taj=new employee();

    System.out.println("This is our first custom class");
    Scanner sc= new Scanner(System.in);
    System.out.println("Enter your name");
     taj.name= sc.nextLine();
    System.out.println("Enter your Id");
     taj.id=sc.nextInt();

    taj.printDetails();


}

}
