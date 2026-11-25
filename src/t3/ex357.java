import java.util.Random;
import java.util.Scanner;

public class ex357 {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner sc = new Scanner(System.in);
        int num = random.nextInt(100);
        int x = 1;
        boolean primo = true;
        boolean guess = false;
        do {
            for (int i = 2; x != 0 && i < num; i++) {
                x = num % i;
                if (x == 0) {
                    primo = false;
                }
            }
            System.out.println("Es primo?(si,no)");
            String respuesta = sc.next();
            if (respuesta.equals("si")) {
                guess = true;
            } else if (respuesta.equals("no")) {
                guess = false;
            } else {
                System.out.println("opcion invalida.");
                guess = primo;
            }
            if (guess != primo) {
                System.out.println("Incorrecto");
            }
        } while (guess != primo);
        System.out.println("Correcto");
        System.out.println(num);
        sc.close();
    } 
}
