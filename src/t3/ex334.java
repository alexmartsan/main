import java.util.Scanner;

public class ex334 {
public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    float nota = 0.0f;
    int opcion = 0;
    int estudiantes = 0;
    while (opcion != 2){
        estudiantes++;
        System.out.println("Introduce la nota del estudiante:");
        int notaEstudiante = sc.nextInt();
        nota = nota+notaEstudiante;
        System.out.println("Continuar? 1.Si 2.No");
        opcion = sc.nextInt();
    }
    float notaMedia = nota/estudiantes;
    System.out.println("La nota media es" + notaMedia);
}
}
