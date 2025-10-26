package app;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileHandler {

    private final static String BASE_PATH = "C:\\Automation\\JavaPRO\\demo\\abc\\File-Handler\\.idea\\files";

    public String writeFile(String fileName, String fileContent) {
        String fullPath = BASE_PATH + fileName + ".txt";

        try (FileWriter fw = new FileWriter(fullPath)) {
            fw.write(fileContent);
            return "Success.";
        } catch (IOException e) {
            return "Failure: " + e.getMessage();
        }
    }

    public String readFile(String path) {
        StringBuilder stringBuilder = new StringBuilder();

        try (FileReader reader = new FileReader(path)) {
            int sym;

            while ((sym = reader.read()) != -1) {
                stringBuilder.append((char) sym);
            }
            return stringBuilder.toString();

        } catch (IOException ex) {
            return "Failure reading file: " + ex.getMessage();
        }
    }
}