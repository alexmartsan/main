package t5;

import java.util.Scanner;

public class ex822 {
    public static int exponente(int n, int ex) {
        if (ex == 0) {
            return 0;
        } else if (ex == 1) {
            return n;
        } else {
            ex--;
            return n * exponente(n, ex);
        }

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int ex = sc.nextInt();
        System.out.println(exponente(n, ex));
    }
}
