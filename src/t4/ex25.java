package t4;

import java.util.Scanner;

public class ex25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] dia = new String[7];
        for (int i = 0; i < 7; i++) {
            System.out.println("Introduce el dia " + (i + 1));
            dia[i] = sc.next();
        }
        System.out.println();
        for (int i = 0; i < 7; i++) {
            System.out.println(dia[i]); 
        }
    }
}
