public class SobrecargaMetodos {
    static int calcularArea(int lado) {
        return lado * lado;
    }

    static double calcularArea(double base, double altura) {
        return base * altura;
    }

    public static void main(String[] args) {
        System.out.println("Cuadrado: " + calcularArea(4));
        System.out.println("Rectangulo: " + calcularArea(4.5, 2.0));
    }
}