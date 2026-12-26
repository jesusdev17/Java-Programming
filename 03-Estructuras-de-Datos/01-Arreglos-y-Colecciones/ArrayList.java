import java.util.List;

public class ArrayList {
    public static void main(String[] args) {
        List<String> servicios = new java.util.ArrayList<>();
        servicios.add("Manicure");
        servicios.add("Pedicure");
        servicios.set(1, "Pedicure Spa");
        System.out.println(servicios);
    }
}