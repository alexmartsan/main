import java.util.Scanner;

public class ex255 {
         public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.print("Introduce la edad: ");
int edad = sc.nextInt();
String resultado = (edad <= 12) ? "Niño"  : (edad <=18) ? "adolescente": (edad <= 30)? "Adulto joven" : "Adulto" ;
System.out.println(resultado);
}
}
