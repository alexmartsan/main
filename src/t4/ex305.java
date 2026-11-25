package t4;

import java.util.Scanner;

public class ex305 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[][] array = new String[3][5];
        int i = 0;
        int j = 0;
        while (i < array.length) {
            while (j < array[0].length) {
                System.out.print("Introduce el numero" + i + "," + j + ":");
                array[i][j] = sc.next();
                j++;
            }
            i++;
        }
        i = 0;
        j = 0;
        while (i < array.length) {
            while (j < array[0].length) {
                System.out.print(array[i][j]);
                j++;
            }
            System.out.println();
            i++;
        }

    }
}
