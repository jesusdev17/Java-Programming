import java.util.Arrays;

public class OrdenamientoInsercion {
    public static void main(String[] args) {
        int[] arr = {12, 11, 13, 5, 6};

        for (int i = 1; i < arr.length; i++) {
            int actual = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] > actual) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = actual;
        }

        System.out.println("Ordenado (Insercion): " + Arrays.toString(arr));
    }
}