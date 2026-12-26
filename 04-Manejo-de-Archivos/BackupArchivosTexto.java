import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class BackupArchivosTexto {
    public static void main(String[] args) throws IOException {
        Path origen = Path.of("04-Manejo-de-Archivos", "notas.txt");
        Path destino = Path.of("04-Manejo-de-Archivos", "notas.bak");
        if (Files.exists(origen)) {
            Files.copy(origen, destino, StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Backup creado: " + destino);
        } else {
            System.out.println("No hay archivo origen para respaldar.");
        }
    }
}