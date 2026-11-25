package t5;

import java.util.Scanner;

public class torreDeHanoi {

    public static void hanoi(int n, int origen, int auxiliar, int destino) {
        if (n == 0) {
            return;
        }
        hanoi(n - 1, origen, destino, auxiliar);
        System.out.println("Mueve " + n + " de " + origen + " a " + destino);
        hanoi(n - 1, auxiliar, origen, destino);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        hanoi(n, 1, 2, 3);
    }

}
