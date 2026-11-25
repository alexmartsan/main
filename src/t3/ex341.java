import java.util.Random;
import java.util.Scanner;

public class ex341 {
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    Random random = new Random();
    int numero = random.nextInt(10);
    int intento;
    do{
    System.out.println("Introduce un numero:");
    intento = sc.nextInt();
    }
    while (numero != intento);
    System.out.println("Correcto.");
}
}
