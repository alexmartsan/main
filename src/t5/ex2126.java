package t5;

import java.util.Scanner;

public class ex2126 {
    public static void simbolo(int num) {
        if (num >=0) {
            System.out.println("Es positivo");
        } else{
            System.out.println("Es negativo");
        }
    }

    public static void par(int num) {
        if (num%2==0) {
            System.out.println("Es par");
        } else {
            System.out.println("Es impar");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un numero");
        int num = sc.nextInt();
        simbolo(num);
        par(num);
    }
}
