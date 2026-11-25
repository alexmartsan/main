import java.util.Scanner;

public class repaso2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String text = "";
        do {
            System.out.println("Escribe (Para salir escribe salir):");
            text = sc.nextLine();
            System.out.println(text);
        } while (!(text.equals("salir")));
    }
}
