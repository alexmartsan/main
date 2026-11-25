import java.util.Scanner;

public class repaso23 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un numero");
        int num = sc.nextInt();
        int x = 1;
        int y = num;
        int space = 0;
        for (int j = 1; j <= num; j++) {
            
            if (y%2!=0) {
               space =  y/ 2; 
            }  else {
                if (((y/2)-1)>=0) {
                    space = (y/2)-1;
                }
            }
            
            System.out.print("1".repeat(space));
            for (int i = 1; i <= x; i++) {
                System.out.print("* ");
            }
                y--;
            
            x++;
            System.out.print("\n");
        }
    }
}
