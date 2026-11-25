package t5;

import java.util.Random;
import java.util.Scanner;

public class ex2128 {
    public static void passgenerator(int length) {
        String passwordLetras = "qwertyuiopasdfghjklñzxcvbnmQWERTYUIOPASDFGHJKLÑZXCVBNM1234567890";
        String password = "";
        Random random = new Random();
        int letra = 0;
        for (int i = 0; i < length; i++) {
            letra = random.nextInt(passwordLetras.length());
            password = password + passwordLetras.charAt(letra);
        }
        System.out.println(password);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce la longitud de la contraseña");
        int length = sc.nextInt();
        passgenerator(length);
    }
}
