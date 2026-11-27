package examen;

import java.util.Scanner;

public class examenpra {
    public static String invert(String string) {
        String invertedString = "";
        int length = string.length();
        for (int i = length - 1; i >= 0; i--) {
            invertedString += string.charAt(i);
        }
        return invertedString;
    }

    public static String octal(int num) {
        String resultado = "";
        int resto = 0;
        do {
            resto = num % 2;
            num = num / 2;
            resultado += resto;

        } while (num >= 2);
        resultado += num;
        resultado = invert(resultado);
        return resultado;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        System.out.println(octal(num));
    }
}
