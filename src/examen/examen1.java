package examen;

import java.util.Scanner;

public class examen1 {
    private static float pi = 3.14f;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Elige una opcion:\n1.Circulo\n2.Triangulo\n3.Cuadrado");
        int opcion = sc.nextInt();
        switch (opcion) {
            case 1:
                System.out.println("introduce el radio:");
                int radio = sc.nextInt();
                System.out.println(circulo(radio));
                break;
            case 2:
                System.out.println("introduce la base:");
                int base = sc.nextInt();
                System.out.println("introduce la altura:");
                int altura = sc.nextInt();
                System.out.println(triangulo(base, altura));
                break;
            case 3:
                System.out.println("Introduce la longitud de el lado:");
                int lado = sc.nextInt();
                System.out.println(cuadrado(lado));
            default:
                break;
        }
    }

    public static float circulo(int radio) {
        float area = radio * radio * pi;
        return area;
    }

    public static int triangulo(int altura, int base) {
        int area = (base * altura) / 2;
        return area;
    }

    public static int cuadrado(int lado) {
        int area = lado * lado;
        return area;
    }
}
