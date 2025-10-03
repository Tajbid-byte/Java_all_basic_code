package firstprogram;
import java.util.Scanner;
public class switchcase {

    public static void main(String[]args){

     Scanner sc=new Scanner(System.in);
     int age=sc.nextInt();
     switch(age){

         case 18:
             System.out.println("you are adult");
             break;
         case 22:
             System.out.println("you are getting job");
             break;

         default:
             System.out.println("You are not qualified");

     }


    }
}
