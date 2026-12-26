public class Recursividad {
    static long factorial(int n) {
        if (n <= 1) {
            return 1; // Caso base
        }
        return n * factorial(n - 1); // Llamada recursiva
    }

    public static void main(String[] args) {
        System.out.println("Factorial de 5: " + factorial(5));
    }
}