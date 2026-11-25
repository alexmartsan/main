import java.util.Scanner;

public class repaso6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce tu nombre y apellidos divididos por ,");
        String nombreApellidos = sc.nextLine();
        int nombreApellidosLength = nombreApellidos.length();
        char letra = '0';
        int endIndex = 0;
        int i = 0;
        do {
            letra = nombreApellidos.charAt(i);
            if (letra == ',') {
                endIndex = i;
            }
            i++;
        } while (letra != ',');
        String nombre = nombreApellidos.substring(0, endIndex);
        String apellidos = nombreApellidos.substring(endIndex, nombreApellidosLength);
        i = 1;
        do {
            letra = apellidos.charAt(i);
            if (letra == ',') {
                endIndex = i;
            }
            i++;
        } while (letra != ',');

        String apellido1 = apellidos.substring(1, endIndex);
        String apellido2 = apellidos.substring(endIndex + 1);
        System.out.println(nombre.toUpperCase());
        System.out.println(apellido1.toLowerCase());
        apellido2 = apellido2.substring(0, 1).toUpperCase() + apellido2.substring(1);
        System.out.println(apellido2);
    }
}
