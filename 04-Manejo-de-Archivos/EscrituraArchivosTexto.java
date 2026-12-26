import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class EscrituraArchivosTexto {
    public static void main(String[] args) throws IOException {
        Path ruta = Path.of("04-Manejo-de-Archivos", "notas.txt");
        Files.writeString(ruta, "Linea 1: Repaso Java\nLinea 2: Archivos\n");
        System.out.println("Escrito en: " + ruta);
    }
}