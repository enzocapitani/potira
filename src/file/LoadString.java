package file;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class LoadString {

    public static String load(String filePath) throws IOException {
        Path path = Path.of(filePath);

        return Files.readString(path);
    }

}
