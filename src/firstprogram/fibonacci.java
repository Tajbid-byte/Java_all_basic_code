package firstprogram;

import java.util.Scanner;

public class fibonacci {
    static int fibo(int n){
        if (n == 1) {
            return 1;
        } else if (n == 0) {
            return 0;
        } else {
            return fibo(n - 1) + fibo(n - 2);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Fibonacci number position: ");
        int n = sc.nextInt();
        int result = fibo(n);
        System.out.println("The Fibonacci number" + result);
    }
}
