package t4;
public class ex315 {
    public static void main(String[] args) {
        int[][] array2 = new int[3][3];
        int[][] array = { { 1, 2, 3 }, { 4, 5, 6},{7, 8, 9} };
        int k = 0;

        for (int i = 0; i < array.length; i++) {
            k = 0;
            for (int j = array[0].length-1; j>=0 ; j--)
            {   
                array2[i][k] = array[j][i];
                k++;
            }
        }
    
        for(int i = 0; i<array2.length;i++){
            for(int j = 0; j<array2[0].length; j++){
                System.out.print(array2[i][j]+" ");
            }
            System.out.println();
        }
    }

}
