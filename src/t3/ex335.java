import java.util.Scanner;

public class ex335 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el tiempo:");
        int tiempo = sc.nextInt();
        while (tiempo != 0) {
            tiempo--;
            System.out.println(tiempo);
        }
        System.out.println("El tiempo se ha acabado.");
    }
}
