class Cliente {
    String nombre;

    Cliente(String nombre) {
        this.nombre = nombre;
    }
}

class Factura {
    void emitir(Cliente cliente, double total) {
        System.out.println("Factura para " + cliente.nombre + " -> S/ " + total);
    }
}

public class Asociacion {
    public static void main(String[] args) {
        Cliente cliente = new Cliente("Jesus");
        Factura factura = new Factura();
        factura.emitir(cliente, 120.0);
    }
}