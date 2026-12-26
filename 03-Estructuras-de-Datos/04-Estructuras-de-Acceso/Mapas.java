import java.util.HashMap;
import java.util.Map;

public class Mapas {
    public static void main(String[] args) {
        Map<String, Double> precios = new HashMap<>();
        precios.put("Corte", 35.0);
        precios.put("Balayage", 180.0);
        System.out.println("Balayage: " + precios.get("Balayage"));
    }
}