import java.util.Scanner;

public class ex344 {
public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int opcion = 0;
    do{
    System.out.println("Elige una opcion:\n1.Calcular el area de un triangulo.\nCalcular el area de un circulo.");
    opcion = sc.nextInt();
    switch (opcion){
        case 1:
            System.out.println("Introduce la base");
            int base = sc.nextInt();
            System.out.println("Introduce la altura");
            int altura= sc.nextInt();
            int areaTriangulo = (base*altura)/2;
            System.out.println("El area es:"+areaTriangulo);
            break;
        case 2:
            System.out.println("Introduce el radio");
            int radio = sc.nextInt();
            float areaCirculo = 3.141592f*radio*radio;
            System.out.println("El area es:"+areaCirculo);
            break;
        case 3:
            break;
        default:
            System.out.print("opcion invallida");
            break;
    }
    } while (opcion != 3);
}
}
