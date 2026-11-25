import java.util.Scanner;

public class ex4 {
        public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
System.out.println("Introduce el primer numero:");
int primerNumero = sc.nextInt();
System.out.println("Introduce el segundo numero:");
int segundoNumero = sc.nextInt();
System.out.println("Introduce el operador (+, -, *, /):");
String operador = sc.next();
int resultado;
switch (operador)
{
case "+":
resultado = primerNumero + segundoNumero;
System.out.print("El resultado es: "+resultado);
break;
case "-":
resultado = primerNumero - segundoNumero;
System.out.print("El resultado es: "+resultado);
break;
case "*":
resultado = primerNumero * segundoNumero;
System.out.print("El resultado es: "+resultado);
break;
case "/":
resultado = primerNumero / segundoNumero;
System.out.print("El resultado es: "+resultado);
break;
default:
System.out.print("Operador invalido");
break;
}
}
}
