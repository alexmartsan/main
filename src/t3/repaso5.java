import java.util.Scanner;

public class repaso5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el numero del dni:");
        int dni = sc.nextInt();
        String letrasDNI = "TRWAGMYFPDXBNJZSQVHLCKE";
        char letra = letrasDNI.charAt(dni % 23);
        System.out.println(dni + "" + letra);
    }
}
