import java.util.Scanner;

public class ex325 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un numero");
        int num = sc.nextInt();
        for (int i = num; i >=1; i--) {
            System.out.println(i);
        }
        
    }
}
