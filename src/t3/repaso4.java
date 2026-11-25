import java.util.Scanner;

public class repaso4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce una frase");
        String frase = sc.nextLine();
        System.out.println("Introduce una letra");
        char letra = sc.next().charAt(0);
        int numLetra = 0;
        for (int i = 0; i < (frase.length()); i++) {
            char fraseLetra = frase.charAt(i);
            if (letra == fraseLetra) {
                numLetra++;
            }
        }
        System.out.println(letra + " aparece " + numLetra + " veces.");
    }
}
