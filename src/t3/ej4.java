import java.util.Scanner;

public class ej4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el valor de la moneda");
        float valor = sc.nextFloat();
        System.out.print("Introduce la moneda de origen(euro o dolar o yen)");
        String monedaOrigen = sc.next();
        System.out.print("Introduce la moneda de destino(euro o dolar o yen)");
        String monedaDestino = sc.next();

        if (monedaOrigen.equals("euro")) {
            if (monedaDestino.equals("dolar")) {
                float valorFinal = valor*1.1f;
                System.out.print(valorFinal);
            } else if (monedaDestino.equals("yen")) {
                float valorFinal = valor*100;
                System.out.print(valorFinal);
            }
        } else if (monedaOrigen.equals("dolar")) {
            if (monedaDestino.equals("euro")) {
                float valorFinal = valor/1.1f;
                System.out.print(valorFinal);
            } else if (monedaDestino.equals("yen")) {
                float valorFinal = valor*90;
                System.out.print(valorFinal);
            }
        } else if (monedaOrigen.equals("yen")){
            if (monedaDestino.equals("dolar")) {
                float valorFinal = valor/90;
                System.out.print(valorFinal);
            } else if (monedaDestino.equals("euro")) {
                float valorFinal = valor/100;
                System.out.print(valorFinal);
            }
        }
    }

}
