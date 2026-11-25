import java.util.Scanner;

public class ex5 {
    public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
System.out.println("Elige el tipo de conversion:  1 para convertir de kilómetros a millas, 2 para convertir de libras a kilogramos, 3 para convertir de grados Celsius a grados Fahrenheit.");
int conversion = sc.nextInt();
System.out.println("Introduce la cantidad:");
int numero = sc.nextInt();
float resultado;
switch (conversion)
{
case 1:
resultado = numero / 1.609344f;
System.out.print("El resultado es: "+resultado+"millas");
break;
case 2:
resultado = numero/2.204623f;
System.out.print("El resultado es: "+resultado+"kilos");
break;
case 3:
resultado = numero*1.8f +32;
System.out.print("El resultado es: "+resultado+"farenheit");
break;
default:
System.out.print("Operador invalido");
break;
}
}
}
