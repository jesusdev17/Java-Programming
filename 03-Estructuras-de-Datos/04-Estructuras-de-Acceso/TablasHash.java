import java.util.Hashtable;

public class TablasHash {
    public static void main(String[] args) {
        Hashtable<String, Integer> stock = new Hashtable<>();
        stock.put("Tinte", 12);
        stock.put("Gel", 8);
        System.out.println("Gel: " + stock.get("Gel"));
    }
}