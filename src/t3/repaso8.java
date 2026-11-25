package t3;

import java.util.Scanner;

public class repaso8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Elige: Triangulo(T), Rectangulo(R), Circulo(C):");
        char opcion = sc.next().charAt(0);
        if (opcion == 'T') {
            System.out.println("Introduce la base.");
            int base = sc.nextInt();
            System.out.println("Introduce la altura");
            int altura = sc.nextInt();
            System.out.println("El area del triangulo es" + (base * altura / 2));
        } else if (opcion == 'R') {
            System.out.print("Introduce el lado 1");
            int lado1 = sc.nextInt();
            System.out.println("Introduce el lado 2");
            int lado2 = sc.nextInt();
            System.out.println("El area del rectangulo es" + (lado1 * lado2));
        } else if (opcion == 'C') {
            System.out.println("Introduce el radio");
            int radio = sc.nextInt();
            System.out.println("El area del circulo es" + (radio * 3.14f));
        } else {
            System.out.print("Error");
        }
    }
}
