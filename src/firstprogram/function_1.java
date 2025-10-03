package firstprogram;
import java.util.Scanner;
public class function_1 {
    static int sum (int x,int y){

          int z=x+y;
        return z;

    }

    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter two number");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sum(a,b);

        System.out.println("The sum is "+c);

    }

}

