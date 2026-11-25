import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {  
        Scanner sc = new  Scanner(System.in);
        System.out.println("Introduce la contraseña");
        int contraseña = sc.nextInt();
        if (contraseña==12345){
            System.out.println("Contraseña correcta");
        } else {
            System.out.println("Contraseña incorrecta");
        }
    }
}
