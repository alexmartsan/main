import java.util.Scanner;

public class ex351 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un numero");
        int num = sc.nextInt();
        int loop = num;
        for(int j = 1; j<=loop;j++){
        for (int i = 1; i <= num; i++) {
            System.out.print("*");
        } 
        num--;
        System.out.print("\n");
    }
    }
}
