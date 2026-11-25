package t5;

public class recurisve {
    public static void main(String[] args) {
        int numero = 5;
        int resultado = factorial(numero);
        System.out.println("El factorial de " + numero + " es: " + resultado);
    }

    // Función recursiva para calcular el factorial
    public static int factorial(int n) {
        // Caso base
        if (n == 0 || n == 1) {
            return 1;
        } else {
            // Caso recursivo
            return n * factorial(n - 1);
        }
    }
}
