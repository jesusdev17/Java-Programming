public class Matriz {
    public static void main(String[] args) {
        int[][] matriz = {
            {1, 2, 3},
            {4, 5, 6}
        };

        System.out.println("Filas: " + matriz.length);
        System.out.println("Columnas fila 0: " + matriz[0].length);
        System.out.println("Elemento [1][2]: " + matriz[1][2]);

        for (int fila = 0; fila < matriz.length; fila++) {
            for (int col = 0; col < matriz[fila].length; col++) {
                System.out.print(matriz[fila][col] + " ");
            }
            System.out.println();
        }
    }
}