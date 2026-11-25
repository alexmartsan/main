import java.util.Random;
import java.util.Scanner;

public class ex345 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        int intento;
        int continuar = 1;
        do {
            int intentos = 4;
            int numero = random.nextInt(10);
            do {
                System.out.println("Introduce un numero:");
                intento = sc.nextInt();
                intentos--;
            } while (numero != intento && intentos > 0);

            if (numero == intento) {
                System.out.println("Correcto.");
            } else {
                System.out.println("Numero de intentos agotados.");
            }

            System.out.println("Continuar?\n1.Si.\n2.No.");
            continuar = sc.nextInt();
        } while (continuar == 1);

    }
}
