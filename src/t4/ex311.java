package t4;

import java.util.Scanner;

public class ex311 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] array = new int[3][3];
        int mayorElemento = 0;
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[0].length; j++) {
                System.out.print("Introduce el numero" + i + "," + j + ":");
                array[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i < array.length; i++) {
            mayorElemento = 0;
            for (int j = 0; j < array[0].length; j++) {
                if (array[i][j] > mayorElemento) {
                    mayorElemento = array[i][j];
                }
            }
            System.out.println("El mayor elemento de la fila " + i + " es:" + mayorElemento);
            System.out.println();
        }

    }
}
