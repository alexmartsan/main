package t6;

import java.util.Scanner;

public class prueba {
    public static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce cuantos metros cuadrados tiene tu casa:");
        double metrosCuadrados = sc.nextDouble();
        System.out.println("Tiene jardin?\n1.Si\n2.No");
        int opcion = sc.nextInt();
        boolean jardin = (opcion == 1) ? true : false;
        Casa casa = new Casa(metrosCuadrados, jardin);
        System.out.println(casa.precio(metrosCuadrados, jardin));
    }
}
