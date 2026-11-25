import java.util.Scanner;

public class repaso7 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce tu nombre:");
        String nombre = sc.next();
        System.out.println("Introduce tu sexo H o M:");
        char sexo = sc.next().charAt(0);
        nombre = nombre.toLowerCase();
        if (sexo == 'H') {
            if (nombre.charAt(0) > 'n') {
                System.out.println("Grupo A");
            } else {
                System.out.println("Grupo B");
            }
        } else if (sexo == 'M') {
            if (nombre.charAt(0) < 'm') {
                System.out.println("Grupo A");
            } else {
                System.out.println("Grupo B");
            }
        }

    }
}
