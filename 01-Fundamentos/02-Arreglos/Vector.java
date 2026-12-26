import java.util.Arrays;

public class Vector {
    public static void main(String[] args) {
        int[] numeros = {10, 20, 30, 40, 50};

        System.out.println("Primer elemento: " + numeros[0]);
        System.out.println("Longitud: " + numeros.length);

        numeros[1] = 25;
        System.out.println("Vector actualizado: " + Arrays.toString(numeros));

        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Indice " + i + ": " + numeros[i]);
        }
    }
}