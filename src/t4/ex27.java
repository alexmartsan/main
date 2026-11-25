package t4;

import java.util.Scanner;

public class ex27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] num = new int[7];
        for (int i = 0; i < 7; i++) {
            System.out.println("Introduce el numero " + (i + 1));
            num[i] = sc.nextInt();
        }
        int numMenor = num[0];
        int numMayor = num[0];
        for(int i = 1; i<7; i++){
            if (num[i]>numMayor) {
                numMayor = num[i];
            }
            if (num[i]<numMenor) {
                numMenor = num[i];
            }
        }
        System.out.println(numMayor);
        System.out.println(numMenor);
    }
}
