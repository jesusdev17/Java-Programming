public class BusquedaSecuencial {
    public static void main(String[] args) {
        int[] datos = {14, 7, 25, 3, 19, 8};
        int objetivo = 25;
        int indice = -1;

        for (int i = 0; i < datos.length; i++) {
            if (datos[i] == objetivo) {
                indice = i;
                break;
            }
        }

        if (indice != -1) {
            System.out.println("Encontrado en el indice: " + indice);
        } else {
            System.out.println("No encontrado");
        }
    }
}