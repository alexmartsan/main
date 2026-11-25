package t5;

import java.util.Scanner;

public class ex824 {
    public static String invertedString = "";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String n = sc.next();
        int letra = n.length();
        System.out.println(invert(n, letra));
    }

    public static String invert(String n, int letra) {
        if (letra > 0) {
            letra--;
            invertedString = invertedString + n.charAt(letra);
            invert(n, letra);
        }
        return invertedString;
    }
}
