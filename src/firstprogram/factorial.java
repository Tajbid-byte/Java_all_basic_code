package firstprogram;
import java.util.Scanner;
public class factorial {
    static int fact(int n){
        if (n==1){
            return 1;
        }
        else if(n==0){

            return 0;

        }
        else{
            return n*fact(n-1);

        }

    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter factorial number:");
        int n=sc.nextInt();
        int result=fact(n);
        System.out.println("The factorial is:"+result);

    }
}
