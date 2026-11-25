import java.util.Scanner;

public class repaso9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Quieres una pizza vegetariana?(Si,No)");
        String eleccion = sc.next();
        eleccion = eleccion.toLowerCase();
        if (eleccion.equals("si")) {
            System.out.println("Ingredientes disponibles:\nPimiento\nTofu\nElige un ingrediente:");
            String ingrediente = sc.next();
            System.out.println("Pizza vegetariana con Mozzarella, Tomate y " + ingrediente);
        } else if (eleccion.equals("no")) {
            System.out.println("Ingredientes disponibles:\nPeperoni\nJamon\nSalmon\nElige un ingrediente:");
            String ingrediente = sc.next();
            System.out.println("Pizza normal con Mozzarella, Tomate y " + ingrediente);
        }
    }
}
