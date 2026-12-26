import java.util.ArrayDeque;
import java.util.Deque;

public class Pilas {
    public static void main(String[] args) {
        Deque<String> pila = new ArrayDeque<>();
        pila.push("Paso 1");
        pila.push("Paso 2");
        System.out.println("Sale (LIFO): " + pila.pop());
        System.out.println("Queda: " + pila);
    }
}