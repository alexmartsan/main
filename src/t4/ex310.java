package t4;

public class ex310 {
    public static void main(String[] args) {
        int[][] array = new int[3][3];
        boolean identidad = true;
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[0].length; j++) {
                if (i != j) {
                    if (array[i][j] != 0) {
                        identidad = false;
                    }
                } else{
                    if (array[i][j] != 1) {
                        identidad = false;
                    }
                }
            }
        }
    }
}
