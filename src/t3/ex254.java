import java.util.Scanner;

public class ex254 {
     public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.print("Introduce la nota: ");
int nota = sc.nextInt();
String resultado = (nota >= 60) ? "Aprobado"  : "Suspendido" ;
System.out.println(resultado);
}
}
