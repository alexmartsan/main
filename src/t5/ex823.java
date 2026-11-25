package t5;

import java.util.Scanner;

public class ex823 {

    public static void cont(int n){
        if (n>0) {
            System.out.println(n);
            n--;
            cont(n);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        cont(n);
    }
}
