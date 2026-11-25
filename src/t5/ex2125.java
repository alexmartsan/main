package t5;

import java.util.Scanner;

public class ex2125 {
    public static void cuadrado(int num){
        int numCuadrado = num*num;
        System.out.println(numCuadrado); 
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un numero");
        int num = sc.nextInt();
        cuadrado(num);
    }
}
