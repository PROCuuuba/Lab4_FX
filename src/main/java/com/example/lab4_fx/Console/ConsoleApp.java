package com.example.lab4_fx.Console;

import com.example.lab4_fx.Core.DataProcessor;
import com.example.lab4_fx.Core.FileUtils;
import com.example.lab4_fx.Models.InputArgs;

import javax.swing.JFileChooser;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class ConsoleApp {

    public static void main(String[] args) {
        InputArgs params = new InputArgs(args);
        String inputFile = params.inputFile;

        if (inputFile == null) {
            JFileChooser chooser = new JFileChooser();
            int result = chooser.showOpenDialog(null);

            if (result == JFileChooser.APPROVE_OPTION) {
                File file = chooser.getSelectedFile();
                inputFile = file.getAbsolutePath();
            } else {
                System.out.println("Файл не выбран, ввод с консоли.");
            }
        }
        String[] lines;

        if (inputFile != null) {
            List<String> data = FileUtils.readLines(inputFile);
            lines = data.toArray(new String[0]);
        } else {
            Scanner scanner = new Scanner(System.in);
            List<String> input = new ArrayList<>();
            System.out.println("Введите числа по одному в строке. Для завершения нажмите Ctrl+D (Mac/Linux) или Ctrl+Z (Windows):");
            while (scanner.hasNextLine()) {
                input.add(scanner.nextLine());
            }
            lines = input.toArray(new String[0]);
        }
        String[] result = DataProcessor.processPipeline(lines);

        System.out.println("Результат:");
        for (String s : result) {
            System.out.println(s);
        }

        if (params.outputFile != null) {
            FileUtils.writeLines(params.outputFile, Arrays.asList(result));
            System.out.println("Результат сохранен в файл: " + params.outputFile);
        }
    }
}