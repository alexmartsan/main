package t4;

import java.util.Scanner;
public class ex312 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] array = new int[3][3];
        int suma = 0;
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[0].length; j++) {
                System.out.print("Introduce el numero" + i + "," + j + ":");
                array[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i < array.length; i++) {
            suma = 0;
            for (int j = 0; j < array[0].length; j++) {
                suma = suma + array[j][i];
            }
            System.out.println(suma);
        }
    }
}
