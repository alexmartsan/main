import java.util.Scanner;

public class ex321 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Itroduce un numero:");
        int num = sc.nextInt();
        if (num % 2 == 0) {
            for (int i = 2; i <= num; num = num - 2) {
                System.out.println(num);
            }
        } else {
            num--;
            for (int i = 2; i <= num; num = num - 2) {
                System.out.println(num);
            }
        }
    }
}
