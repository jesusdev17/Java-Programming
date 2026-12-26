import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Grafos {
    public static void main(String[] args) {
        Map<String, List<String>> grafo = new HashMap<>();
        grafo.put("A", List.of("B", "C"));
        grafo.put("B", List.of("D"));
        grafo.put("D", List.of());
        System.out.println("Vecinos de A: " + grafo.get("A"));
    }
}