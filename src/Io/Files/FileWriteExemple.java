package Io.Files;

import java.io.*;

// ESCRITA
public class FileWriteExemple {
    public static void main(String[] args) throws IOException {
        try(
             BufferedWriter writer = new BufferedWriter(
                new FileWriter("arquivo.txt"))) {
            writer.write("Olá mundo");
            writer.newLine();
            writer.write("segunda linha.");
            writer.newLine();
            writer.write("top 1 mundial");
            writer.newLine();
            writer.write("top 2 mundial");
            writer.newLine();
            writer.write("top 3 mundial");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}