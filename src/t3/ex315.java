import java.util.Scanner;

public class ex315 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un numero");
        int num = sc.nextInt();
        for (int i = 1; i <=10; i++) {
            int x = num*i;
            System.out.println(x);
        }
    }
}
