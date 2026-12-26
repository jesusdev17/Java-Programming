import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class LecturaArchivosTexto {
    public static void main(String[] args) throws IOException {
        Path ruta = Path.of("04-Manejo-de-Archivos", "notas.txt");
        if (Files.exists(ruta)) {
            System.out.println(Files.readString(ruta));
        } else {
            System.out.println("No existe notas.txt todavia.");
        }
    }
}