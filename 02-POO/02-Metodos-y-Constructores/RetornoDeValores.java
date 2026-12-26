public class RetornoDeValores {
    static int multiplicar(int a, int b) {
        return a * b;
    }

    static boolean esMayorDeEdad(int edad) {
        return edad >= 18;
    }

    public static void main(String[] args) {
        int producto = multiplicar(6, 7);
        System.out.println("Producto: " + producto);
        System.out.println("Mayor de edad: " + esMayorDeEdad(20));
    }
}