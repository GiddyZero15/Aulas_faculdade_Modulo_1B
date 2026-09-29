package Io.Files;

import javax.swing.*;
import java.io.*;
import java.io.BufferedReader;

//leitura
public class FileReadExemple {
    public static void main(String[] args) throws IOException {
        try(
                BufferedReader reader = new BufferedReader(
                new FileReader("arquivo.txt"))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                System.out.println(linha);
            }
        } catch (IOException e ) {
            e.printStackTrace();
        }


    }
}