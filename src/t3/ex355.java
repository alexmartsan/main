import java.util.Scanner;

public class ex355 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un numero");
        int num = sc.nextInt();
        int x = 1;
        int y = num;
        for (int j = 1; j <= num; j++) {
            int space =  y/ 2;
            System.out.print(" ".repeat(space));
            for (int i = 1; i <= x; i++) {
                System.out.print(i);
            }
            y--;
            x++;
            System.out.print("\n");
        }
    }
}
