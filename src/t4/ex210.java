package t4;

import java.util.Scanner;

public class ex210 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] num = new int[7];
        for (int i = 0; i < 7; i++) {
            System.out.println("Introduce el numero " + (i + 1));
            num[i] = sc.nextInt();
        }
        int par = 0;
        for(int i=0; i<7;i++){
            if(num[i]%2==0){
                par++;
            }
        }
        System.out.println("Hay "+par+" numeros pares.");
    }
}
