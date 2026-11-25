package t4;

public class ex602 {
    public static void main(String[] args) {
        String[] array = { "Hola", "buenos", "días" };
        String palabras = "";
        for (String palabra : array) {
            palabras = palabras + palabra;
        }
        System.out.println(palabras);
    }
}
