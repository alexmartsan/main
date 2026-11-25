public class repaso25 {
    public static void main(String[] args) {
        double a = 15.0, b = 4.0;
        char op = '/';
        double resultado;
        switch (op) {
            case '+': 
resultado = a + b; 
break;
            case '-': 
resultado = a - b; 
break;
            case '*': 
resultado = a * b; 
break;
            case '/':
                if (b == 0) { 
System.out.println("Error: división por cero"); 
return; 
}
                resultado = a / b; 
    break;
            default:
                System.out.println("Operador no válido"); return;
        }
        System.out.printf("%.1f %c %.1f = %.2f%n", a, op, b, resultado);
    }
}
