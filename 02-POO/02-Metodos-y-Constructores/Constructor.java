public class Constructor {
    String marca;
    int anio;

    Constructor(String marca, int anio) {
        this.marca = marca;
        this.anio = anio;
    }

    public static void main(String[] args) {
        Constructor auto = new Constructor("Toyota", 2024);
        System.out.println(auto.marca + " - " + auto.anio);
    }
}