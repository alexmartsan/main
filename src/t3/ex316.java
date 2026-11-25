package t3;
import java.util.Scanner;

public class ex316 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un numero");
        int num = sc.nextInt();
        int primero = 0;
        int segundo = 1;
        int fibonacci = 0;
        for (int i = 1; i <= num; i++) {
            System.out.println(fibonacci);
            fibonacci = segundo + primero;
            segundo = primero;
            primero = fibonacci;
            
        }
        
    }
}
