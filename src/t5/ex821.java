package t5;

import java.util.Scanner;

public class ex821 {
    public static int suma(int n) {
        if (n > 0) {
            return n + suma(n - 1);
        } else {
            return 0;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(suma(n));
    }
}
