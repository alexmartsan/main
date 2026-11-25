package t4;

import java.util.Scanner;

public class ex302 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] array = new int[3][5];

        for(int i = 0; i<array.length;i++){
            for(int j = 0; j<array[0].length; j++){
                System.out.print("Introduce el numero"+i+","+j+":");
                array[i][j] = sc.nextInt();
            }
        }
        
        for(int i = 0; i<array.length;i++){
            for(int j = 0; j<array[0].length; j++){
                System.out.print(array[i][j]);
            }
            System.out.println();
        }
    }
}
