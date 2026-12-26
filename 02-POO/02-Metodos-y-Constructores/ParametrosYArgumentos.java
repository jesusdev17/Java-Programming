public class ParametrosYArgumentos {
    // 'nombre' y 'veces' son parametros
    static void repetirSaludo(String nombre, int veces) {
        for (int i = 0; i < veces; i++) {
            System.out.println("Hola, " + nombre);
        }
    }

    public static void main(String[] args) {
        // "Jesus" y 2 son argumentos
        repetirSaludo("Jesus", 2);
    }
}