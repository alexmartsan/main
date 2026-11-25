import java.util.Scanner;
public class ex252 {
    public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.print("Introduce un numero: ");
int num = sc.nextInt();
String text = (num % 2 == 0) ? " es par." : " es impar." ;
System.out.println(num + text);
}
}
