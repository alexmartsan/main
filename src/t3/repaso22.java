public class repaso22 {
    public static void main(String[] args) {
        String hola = "hola";
        int length = hola.length();
        String aloh = "";
        for(int i =--length;i>=0;i--){
            aloh = aloh + hola.charAt(i);
        }
        System.out.println(aloh);
    }
}
