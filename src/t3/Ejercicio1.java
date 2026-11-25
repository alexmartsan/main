import java.util.Scanner;  

public class Ejercicio1 {  
    public static void main(String[] args) {  
        Scanner sc = new  Scanner(System.in);
        System.out.println("Introduce un numero");
        int numero = sc.nextInt();
        if (numero>0){
            System.out.println("El numero es positivo");
        } else if (numero<0){
            System.out.println("El numero es negativo");
        } else {
            System.out.println("El numero es 0");
        }
    }
} 