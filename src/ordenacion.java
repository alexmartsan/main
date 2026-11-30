
public class ordenacion {

    public static int[] dividir(int[] array, int n) {
        if (n < 2) {
            return array;
        }
        int div = n / 2;
        int[] primero = new int[div];
        int[] segundo = new int[n - div];

        for (int i = 0; i < div; i++) {
            primero[i] = array[i];
        }
        for (int i = div; i < n; i++) {
            segundo[i - div] = array[i];
        }
        dividir(primero, div);
        dividir(segundo, n - div);
        return merge(primero, segundo, div, n);
    }

    public static int[] merge(int[] primero, int[] segundo, int prime, int segun) {
        int[] result = new int[prime + segun];
        int i = 0;
        int j = 0;
        int k = 0;
        while (i < prime && j < segun) {
            if (prime < segun) {

                result[k++] = primero[i++];
            } else {
                result[k++] = segundo[j++];
            }
        }
        while (i < prime) {
            result[k++] = primero[i++];
        }
        while (j < segun) {
            result[k++] = segundo[j++];
        }
        return result;
    }

    public static void main(String[] args) {
        int array[] = { 9, 8, 7, 6, 5, 4, 3, 2, 1 };
        int n = array.length;
        dividir(array, n);
        for(int i = 0; i<n;i++){
            
            System.out.println(array[i]);
        }
        
    }
}
