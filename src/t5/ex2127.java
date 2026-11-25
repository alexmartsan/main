package t5;

import java.util.Scanner;

public class ex2127 {
    public static void vocales(String palabra) {
        String palabraVocales = palabra.toLowerCase();
        int vocal = 0;
        for (int i = 0; i < palabraVocales.length(); i++) {
            char letra = palabraVocales.charAt(i);
            if (letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u') {
                vocal++;
            }
        }
        System.out.println(vocal);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce una palabra");
        String palabra = sc.next();
        vocales(palabra);
    }
}
