import java.util.Scanner;

public class Ejercicio9 {
    public static void main(String[] args) {  
        Scanner sc = new  Scanner(System.in);
        System.out.println("Introduce tu nombre");
        String nombre = sc.next();
        if (nombre.equals("Pedro")){
            System.out.println("Tu nombre es Pedro");
            System.out.println("Introduce tu edad");
            int edad = sc.nextInt();
            if (edad>=18) {
                System.out.println("Pedro es mayor de edad");
            } else{
                System.out.println("Pedro es menor de edad");
            }
        } else {
            System.out.println("Tu nombre no es Pedro");
        }
    }
}
