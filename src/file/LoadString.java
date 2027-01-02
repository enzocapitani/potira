package file;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class LoadString {

    public static String load(String filePath) throws IOException {
        Path path = Path.of(filePath);

        String readedString = Files.readString(path);

        String replaced = readedString.replace("\r", "");

        return replaced;
    }

}
