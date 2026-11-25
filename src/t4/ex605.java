package t4;

public class ex605 {
    public static void main(String[] args) {
        String[] array = { "Hola", "buenos", "días" };
        for (String palabra : array) {
            palabra = palabra.substring(0,3) + "1"; 
            System.out.println(palabra); 
        }
    }
}
