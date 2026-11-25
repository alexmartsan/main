import java.util.Scanner;

public class ex323 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un numero");
        int num = sc.nextInt();
        
        for (int i = 1; i <= num; num--) {
            System.out.println("*".repeat(num));
        }
    }
}
