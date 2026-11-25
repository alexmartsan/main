import java.util.Scanner;

public class ex342 {
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int numeroTotal = 0;
    int opcion = 0;
    int divisor = 0;

    do{
        ++divisor;
        System.out.println("Introduce un numero entero");
        int numero = sc.nextInt();
        numeroTotal = numeroTotal+numero;
        System.out.println("Continuar? 1.Si 2.No");
        opcion = sc.nextInt();
    }while (opcion != 2);
    float promedio = numeroTotal/divisor;
    System.out.println("El promedio es: " + promedio);
}
}

