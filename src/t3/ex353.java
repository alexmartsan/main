public class ex353 {
    public static void main(String[] args) {
        int x = 1;
        while (x <= 10) {
            int y = 1;
            while (y <= 10) {
                int num = x * y;
                System.out.print(num + ",");
                y++;
            }
            x++;
            System.out.println("\n");
        }
    }
}
