package t4;

import java.util.Scanner;

public class ex306 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] array = new int[3][3];
        int[][] array2 = new  int[3][3];
        int[][] arrayResultado = new  int[3][3];
        for(int i = 0; i<array.length;i++){
            for(int j = 0; j<array[0].length; j++){
                System.out.print("Introduce en el array 1 el numero"+i+","+j+":");
                array[i][j] = sc.nextInt();
                System.out.print("Introduce en el array 2 el numero"+i+","+j+":");
                array2[i][j] = sc.nextInt();
                arrayResultado[i][j] = array[i][j]*array2[i][j];
            }
        }
        for(int i = 0; i<arrayResultado.length;i++){
            for(int j = 0; j<arrayResultado[0].length; j++){
                System.out.print(arrayResultado[i][j]+",");
            }
            System.out.println();
        }
    }
}
