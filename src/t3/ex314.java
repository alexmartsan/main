import java.util.Scanner;
public class ex314 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("Introduce un numero");
         int num = sc.nextInt();
         int x = 1;
         int y = 1;
         for(int i = 1; i<num;i++){
            y++;
             x = x*y;
         }
        System.out.println(x);
    }
}
