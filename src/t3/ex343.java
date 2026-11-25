import java.util.Scanner;
public class ex343 {
    public static void main(String[] args) {  
        Scanner sc = new  Scanner(System.in);
        boolean valida = false;
        do{
        System.out.println("Introduce una contraseña");
        String passwrd = sc.next();
        if (passwrd.length()>=8){
            if (!(passwrd.toLowerCase().equals(passwrd)) && !(passwrd.toLowerCase().equals(passwrd))) {
                if (passwrd.contains("0") || passwrd.contains("1") || passwrd.contains("2") || passwrd.contains("3") || passwrd.contains("4") || passwrd.contains("5") || passwrd.contains("6") || passwrd.contains("7") || passwrd.contains("8") || passwrd.contains("9")) {
                    System.out.println("Contraseña valida");
                    valida = true;
                }
            }
        } else {
            System.out.println("Contraseña invalida");
        }
        } while(!valida);
    }
}

