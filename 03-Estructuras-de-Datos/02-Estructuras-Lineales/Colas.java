import java.util.ArrayDeque;
import java.util.Queue;

public class Colas {
    public static void main(String[] args) {
        Queue<String> cola = new ArrayDeque<>();
        cola.offer("Cliente 1");
        cola.offer("Cliente 2");
        System.out.println("Atendido (FIFO): " + cola.poll());
        System.out.println("Espera: " + cola);
    }
}