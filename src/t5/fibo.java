package t5;

import java.util.Scanner;

public class fibo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        System.out.println(fibon(n));

    }

    public static int fibon(int n) {
        if (n <= 1) {
            return (n);
        } else {
            return (fibon(n - 1) + fibon(n - 2));
        }
    }
}
