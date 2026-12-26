import java.util.LinkedList;

public class ListasEnlazadas {
    public static void main(String[] args) {
        LinkedList<String> turnos = new LinkedList<>();
        turnos.add("Ana");
        turnos.addFirst("Maria");
        turnos.addLast("Lucia");
        turnos.removeFirst();
        System.out.println(turnos);
    }
}