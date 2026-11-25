import java.util.Scanner;
public class ex1 {

public static void main(String[] args)
{
Scanner sc = new Scanner(System.in);
System.out.println("Introduce la nota:");
int nota = sc.nextInt();
switch (nota)
{
case 0,1,2,3,4:
System.out.print("Suspenso");
break;
case 5,6,7:
System.out.print("Bien");
break;
case 8,9:
System.out.print("Notable");
break;
case 10:
System.out.print("Excelente");
break;
default:
System.out.print("Nota invalida");
break;
}
}
}

