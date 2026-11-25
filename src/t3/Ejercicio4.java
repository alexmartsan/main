import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {  
        Scanner sc = new  Scanner(System.in);
        System.out.println("Introduce el precio");
        int precio = sc.nextInt();
        if (precio==10){
            System.out.println("El precio es 10");
        } else if (precio==50) {
            System.out.print("El precio es 50");
        } else {
            System.out.println("El precio no es ni 10 ni 50");
        }
    }    
}
