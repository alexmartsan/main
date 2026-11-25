import java.util.Random;
import java.util.Scanner;

public class ex331 {
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    Random random = new Random();
    int numero = random.nextInt(10);
    System.out.println("Introduce un numero:");
    int intento = sc.nextInt();
    while (numero != intento){
        System.out.println("Prueba otra vez");
        intento = sc.nextInt();
    }
    System.out.print("Correcto.");
}
}
