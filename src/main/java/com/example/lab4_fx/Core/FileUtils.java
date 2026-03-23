package com.example.lab4_fx.Core;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileUtils {

    public static List<String> readLines(String fileName) {
        List<String> lines = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {

            String line;

            while ((line = br.readLine()) != null) {
                lines.add(line);
            }

        } catch (Exception e) {
            System.out.println("Ошибка чтения файла");
        }
        return lines;
    }

    public static void writeLines(String fileName, List<String> lines) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName))) {

            for (String line : lines) {
                pw.println(line);
            }

        } catch (Exception e) {
            System.out.println("Ошибка записи файла");
        }
    }
}