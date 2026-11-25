import java.util.Scanner;

public class ex333 {
public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        while (opcion != 4) {
            System.out.println("Elige una opcion\n1.Agregar producto.\n2.Eliminar producto.\n3.Actualizar stock.\n4.Salir");
             opcion = sc.nextInt();
            switch (opcion)
            {
                case 1: 
                    System.out.println("Producto agregado");
                break;
                case 2:
                    System.out.println("Producto eliminado");
                break;
                case 3:
                    System.out.println("Stock actualizado");
                break;
                case 4:
                    System.out.println("Saliendo...");
                break;
                default:
                    System.out.println("Opcion invalida");
                break;
        }
    }
}
}
