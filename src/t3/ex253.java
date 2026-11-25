import java.util.Scanner;

public class ex253 {
 public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.print("Introduce el precio: ");
int num = sc.nextInt();
float numDescuento = (num >= 100) ? num*0.9f  : num ;
System.out.println("El precio final es" + numDescuento);
}
}
