abstract class Figura {
    abstract double calcularArea();

    void describir() {
        System.out.println("Area: " + calcularArea());
    }
}

class Rectangulo extends Figura {
    private final double base;
    private final double altura;

    Rectangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    @Override
    double calcularArea() {
        return base * altura;
    }
}

public class ClaseAbstracta {
    public static void main(String[] args) {
        Figura figura = new Rectangulo(5, 3);
        figura.describir();
    }
}