package com.example.lab4_fx.Core;

import java.util.ArrayList;
import java.util.List;

public class DataProcessor {

    public static void processVariant1(List<Integer> list) {
        int insertPos = 0;

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i) < 0) {
                int value = list.get(i);

                list.remove(i);
                list.add(insertPos, value);

                insertPos++;
            }
        }
    }

    public static String[] processPipeline(String[] input) {
        List<Integer> numbers = new ArrayList<>();

        for (String s : input) {
            try {
                numbers.add(Integer.parseInt(s.trim()));
            } catch (Exception e) {
                System.out.println("Ошибка преобразования: " + s);
            }
        }
        processVariant1(numbers);

        String[] result = new String[numbers.size()];

        for (int i = 0; i < numbers.size(); i++) {
            result[i] = String.valueOf(numbers.get(i));
        }

        return result;
    }
}