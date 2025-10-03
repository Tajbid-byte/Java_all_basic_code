package firstprogram;
import java.util.Scanner;
public class Array_1 {
    public static void main(String[]args){

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the no of element of the Array:");
        int n=sc.nextInt();

        int[]arr=new int[n];

        System.out.println("Enter the element of the Array:");
        for (int i=0;i<n;i++){
            arr[i]=sc.nextInt();

        }

      for (int i=0;i<n;i++){

        System.out.println("The Array elements are:" +arr[i]);

      }

    }
}
