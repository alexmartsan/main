package t5;

import java.util.Scanner;

public class ex2122 {
        public static void suma(int num1, int num2) {
        int resultado = num1 + num2;
        System.out.println("La suma de " + num1 + " y " + num2 + " es: " + resultado);
    }

    public static void resta(int num1, int num2) {
        int resultado = num1 - num2;
        System.out.println("La suma de " + num1 + " y " + num2 + " es: " + resultado);
    }

    public static void division(int num1, int num2) {
        int resultado = num1 / num2;
        System.out.println("La suma de " + num1 + " y " + num2 + " es: " + resultado);
    }

    public static void multiplicacion(int num1, int num2) {
        int resultado = num1 * num2;
        System.out.println("La suma de " + num1 + " y " + num2 + " es: " + resultado);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el primer número: ");
        int numero1 = sc.nextInt();
        System.out.print("Ingrese el segundo número: ");
        int numero2 = sc.nextInt();
        System.out.println("Elige una opcion:\n1.suma\n2.resta\n3.division\n4.multiplicacion\n5.Salir");
        int opcion = sc.nextInt();
        switch (opcion) {
            case 1:
                suma(numero1, numero2);
                break;
            case 2:
                resta(numero1, numero2);
                break;
            case 3:
                division(numero1, numero2);
                break;
            case 4:
                multiplicacion(numero1, numero2);
                break;
            case 5:
                break;
            default:
                System.out.println("Error");
                break;
        }
    }
}
