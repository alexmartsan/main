import java.util.Scanner;
public class ex251 {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.print("Introduce el primer numero: ");
int num1 = sc.nextInt();
System.out.print("Introduce el segundo numero: ");
int num2 = sc.nextInt();
int num = (num1 > num2) ? num1 : num2 ;
System.out.println(num + " es mayor.");
}
}