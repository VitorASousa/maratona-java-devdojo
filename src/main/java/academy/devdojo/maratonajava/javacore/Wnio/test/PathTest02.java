package academy.devdojo.maratonajava.javacore.Wnio.test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class PathTest02 {
    public static void main(String[] args) {
        Path pastaPath = Paths.get("pasta");
        try {
            if (Files.notExists(pastaPath)) {
                Files.createDirectory(pastaPath);
            }

            Path subpastaPath = Paths.get("pasta/subpasta/subsubpasta");
            Path subPastaDirectory = Files.createDirectories(subpastaPath);

            Path filePath = Paths.get(subpastaPath.toString(), "file.txt");
            if (Files.notExists(filePath)){
                Path filePathCreated = Files.createFile(filePath);
            }

            Path source = filePath;
            Path target = Paths.get(filePath.getParent().toString(), "file_renamed.txt");
            Files.copy(source, target);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
}
