import java.util.Scanner;

public class ex322 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Itroduce un numero:");
        int num = sc.nextInt();
        int x = 0;
        if (num % 2 != 0) {
            for (int i = 1; i <= num; num = num - 2) {
                x = x + num;
            }
            System.out.println(x);
        } else {
            num--;
            for (int i = 2; i <= num; num = num - 2) {
                x = x + num;
            }
            System.out.println(x);
        }
    }
}
