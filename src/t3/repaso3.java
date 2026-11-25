import java.util.Scanner;

public class repaso3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un nueva contraseña");
        String password = sc.next();
        String passwordAgain = "";
        do {
            System.out.println("Vuelve a introducir la contraseña");
            passwordAgain = sc.next();
        } while (!(password.equals(passwordAgain)));
    }
}
