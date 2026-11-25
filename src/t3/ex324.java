import java.util.Scanner;

public class ex324 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un numero");
        int num = sc.nextInt();
        int x = 1;
        int y = num;
        for (int i = num; i > 1; i--) {
            x = x * y;
            y--;
        }
        System.out.println(x);
    }
}
