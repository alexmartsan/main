import java.util.Scanner;

public class ej2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingresa el lado a: ");
        int a = sc.nextInt();
        System.out.println("Ingresa el lado b: ");
        int b = sc.nextInt();
        System.out.println("Ingresa el lado c: ");
        int c = sc.nextInt();
        System.out.println("Ingresa la altura desde c: ");
        int h = sc.nextInt();
        if (a == b && a==c) {
            float area = c/2*h;
            System.out.print("El area del triangulo equilatero es: " + area);
        } else if (a == b || a == c || b == c) {
            float area = c/2*h;
            System.out.print("El area del triangulo isosceles es: " + area);
        } else {
            float area = c/2*h;
            System.out.print("El area del triangulo escaleno es: " + area);
        }
    }
}

