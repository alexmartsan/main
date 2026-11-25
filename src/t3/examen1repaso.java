import java.util.Scanner;

public class examen1repaso {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(">>");
        int num1 = sc.nextInt();
        System.out.println(">>");
        int num2 = sc.nextInt();
        int divisor = 0;
        if (num1>num2) {
            divisor = num2;
            while (num1%divisor!=0 && num2%divisor!=0) {
                divisor--;
            }
            System.out.println(divisor);
        }
    }
}
