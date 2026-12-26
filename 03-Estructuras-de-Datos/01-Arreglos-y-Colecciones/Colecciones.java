import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Colecciones {
    public static void main(String[] args) {
        List<Integer> numeros = new ArrayList<>(List.of(30, 10, 20));
        Collections.sort(numeros);
        System.out.println("Min: " + Collections.min(numeros));
        System.out.println("Ordenada: " + numeros);
    }
}