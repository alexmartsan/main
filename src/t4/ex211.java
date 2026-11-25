package t4;

import java.util.Scanner;

public class ex211 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] num = new int[7];
        for (int i = 0; i < 7; i++) {
            System.out.println("Introduce el numero " + (i + 1));
            num[i] = sc.nextInt();
        }
        for (int i = 0; i < 6; i++) {
            for ( int j = i+1; j<7;j++){
                if(num[i]==num[j]){
                    num[i]=0;
                }
            }
        }
        for (int i = 0; i<7;i++){
        System.out.println(num[i]);
        }

    }
}
