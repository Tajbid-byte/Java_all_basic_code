package firstprogram;
import java.util.Scanner;
public class switchcase_1 {

    public static void main(String[]args){
     Scanner sc=new Scanner(System.in);

        char var=sc.next().charAt(0);

        switch(var){

            case'r':
                System.out.println("You are a motherfucker");
                break;
            case'y':
                System.out.println("You are stupid");
                break;

            default:
                System.out.println("Hello motherfucker");

        }

    }
}
