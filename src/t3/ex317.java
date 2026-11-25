import java.util.Scanner;

public class ex317 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un numero");
        int num = sc.nextInt();
        int x = 1;
        for (int i = 2; x != 0 && i < num; i++) {
            x = num % i;
            if (x == 0) {
                System.out.println("No es primo");
            }
        }
        if (x != 0) {
            System.out.println(num + " es primo.");
        }

    }
}
