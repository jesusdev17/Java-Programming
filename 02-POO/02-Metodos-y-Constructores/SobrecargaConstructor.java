public class SobrecargaConstructor {
    String titulo;
    int paginas;

    SobrecargaConstructor() {
        this("Sin titulo", 0);
    }

    SobrecargaConstructor(String titulo) {
        this(titulo, 100);
    }

    SobrecargaConstructor(String titulo, int paginas) {
        this.titulo = titulo;
        this.paginas = paginas;
    }

    public static void main(String[] args) {
        SobrecargaConstructor l1 = new SobrecargaConstructor();
        SobrecargaConstructor l2 = new SobrecargaConstructor("Java Basico");
        SobrecargaConstructor l3 = new SobrecargaConstructor("POO Avanzada", 320);

        System.out.println(l1.titulo + " (" + l1.paginas + ")");
        System.out.println(l2.titulo + " (" + l2.paginas + ")");
        System.out.println(l3.titulo + " (" + l3.paginas + ")");
    }
}