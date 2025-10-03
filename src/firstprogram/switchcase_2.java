package firstprogram;

import java.util.Scanner;

public class switchcase_2 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);

        String var=sc.nextLine();

        switch(var){

            case"Tajbid":
                System.out.println("Tajbid is a good,caring,loving and loyal boy");
                break;
            case"Shuvra":
                System.out.println("Shuvra used to be a play girl once upon a time ");
                break;

            default:
                System.out.println("Hello girls and boys");

        }

    }
}






