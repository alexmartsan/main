package t5;

import java.util.Scanner;

public class ex2123 {
    public static void concat(String palabra1, String palabra2){
        String palabra = palabra1 + palabra2;
        System.out.println(palabra);
    }

    public static void substring(String palabra,int start, int end){
        String subpalabra = palabra.substring(start, end);
        System.out.println(subpalabra);
    }

    public static void length(String palabra){
        int palabraLength = palabra.length();
        System.out.println(palabraLength);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Elige una opcion:\n1.Concatena dos palabras\n2.Extrae subcadena de una cadena de caracteres\n3.Longitud de una cadena de caracteres\n4.Salir");
        int opcion = sc.nextInt();
        switch (opcion) {
            case 1:
                System.out.println("Introduce la primera palabra:");
                String palabra1 = sc.next();
                System.out.println("Introduce la segunda palabra:");
                String palabra2 = sc.next();
                concat(palabra1, palabra2);
                break;
            case 2:
                System.out.println("Introduce una palabra");
                String palabra = sc.next();
                System.out.println("Introduce la posicion 1 del index");
                int start = sc.nextInt();
                System.out.println("Introduce la posicion 2 del index");
                int end = sc.nextInt();
                substring(palabra, start, end);
                break;
            case 3:
                System.out.println("Introduce una palabra");
                String palabralength = sc.next();
                length(palabralength);
                break;
            case 4:
                break;
            default:
                break;
        }
    }
}
