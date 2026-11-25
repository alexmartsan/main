import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {  
        Scanner sc = new  Scanner(System.in);
        System.out.println("Introduce tu nombre");
        String nombre = sc.next();
        if (nombre.equals("Pedro")){
            System.out.println("Tu nombre es Pedro");
        } else {
            System.out.println("Tu nombre no es Pedro");
        }
    }
}
