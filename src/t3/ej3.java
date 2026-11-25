import java.util.Scanner;

public class ej3 {
    public static void main(String[] args) {  
        Scanner sc = new  Scanner(System.in);
        System.out.println("Introduce una contraseña");
        String passwrd = sc.next();
        if (passwrd.length()>=8){
            if (!(passwrd.toLowerCase().equals(passwrd)) && !(passwrd.toLowerCase().equals(passwrd))) {
                if (passwrd.contains("0") || passwrd.contains("1") || passwrd.contains("2") || passwrd.contains("3") || passwrd.contains("4") || passwrd.contains("5") || passwrd.contains("6") || passwrd.contains("7") || passwrd.contains("8") || passwrd.contains("9")) {
                    System.out.println("Contraseña valida");
                    boolean valida = true;
                }
            }
        } else {
            System.out.println("Contraseña invalida");
        }
    }
}
