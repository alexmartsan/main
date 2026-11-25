import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {  
        Scanner sc = new  Scanner(System.in);
        System.out.println("Introduce el precio");
        int numero = sc.nextInt();
        if (numero>=10 && numero<=50){
            System.out.println("El precio esta dentro del rango");
        } else {
            System.out.println("El precio esta fuera del rango");
        }
    }
}
