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
            resto = num % 16;
            num = num / 16;
            if (resto == 10) {
                resultado += "A";
            } else if (resto == 11) {
                resultado += "B";
            } else if (resto == 12) {
                resultado += "C";
            } else if (resto == 13) {
                resultado += "D";
            } else if (resto == 14) {
                resultado += "E";
            } else if (resto == 15) {
                resultado += "F";
            } else {
                resultado += resto;
            }
        } while (num >= 16);
        if (num == 10) {
            resultado += "A";
        } else if (num == 11) {
            resultado += "B";
        } else if (num == 12) {
            resultado += "C";
        } else if (num == 13) {
            resultado += "D";
        } else if (num == 14) {
            resultado += "E";
        } else if (num == 15) {
            resultado += "F";
        } else {
            resultado += num;
        }
        resultado = invert(resultado);
        return resultado;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        System.out.println(octal(num));
    }
}
