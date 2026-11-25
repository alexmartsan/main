package t4;

public class ex603 {
    public static void main(String[] args) {
        String[] array = { "Hola", "buenos", "días" };
        int i = 0;
        for (String palabra : array) {
            if (palabra.contains("a")) {
                i++;
            }
        }
        System.out.println(i);
    }
}
