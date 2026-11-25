import java.util.Scanner;

public class ej5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Itroduce la nota: ");
        int nota = sc.nextInt();
        if (nota>=9 && nota<=10 ) {
            System.out.print("Tienes beca de 50%");
        } else if (nota>=8 && nota<9) {
            System.out.print("Tienes beca de 30%");
        } else if (nota>=7 && nota<8) {
            System.out.print("Tienes beca de 10%");
        } else  {
            System.out.print("No tienes beca");
        }
    }
}
