package io.github.shogeo.firstproject;

import java.util.ArrayList;
import java.util.Arrays;

public class Calculator {
    public static String calculate(String task) {

        ArrayList<String> parts = new ArrayList<>(Arrays.asList(task.split(" ")));

        int closeIndex = -1;
        int openIndex = -1;

        for (int i = 0; i < parts.size(); i++) {
            if (parts.get(i).equals(")")) {
                closeIndex = i;
                for (int j = i; j >= 0; j--) {
                    if (parts.get(j).equals("(")) {
                        openIndex = j;
                        break;
                    }
                }

                String subTask = String.join(" ", parts.subList(openIndex + 1, closeIndex));
                String result = calculate(subTask);

                parts.subList(openIndex, closeIndex + 1).clear();
                parts.add(openIndex, result);

                return calculate(String.join(" ", parts));
            }
        }

        for (int i = 0; i < parts.size(); i++) {
            if (parts.get(i).equals("^")) {
                double result = Math.pow(Double.parseDouble(parts.get(i - 1)), Double.parseDouble(parts.get(i + 1)));
                parts.remove(i + 1);
                parts.remove(i);
                parts.remove(i - 1);
                parts.add(i - 1, String.valueOf(result));
                i -= 2;
            }
        }

        for (int i = 0; i < parts.size(); i++) {
            if (parts.get(i).equals("*")) {
                double result = Double.parseDouble(parts.get(i - 1)) * Double.parseDouble(parts.get(i + 1));
                parts.remove(i + 1);
                parts.remove(i);
                parts.remove(i - 1);
                parts.add(i - 1, String.valueOf(result));
                i -= 2;
            } else if (parts.get(i).equals("/")) {
                double result = Double.parseDouble(parts.get(i - 1)) / Double.parseDouble(parts.get(i + 1));
                parts.remove(i + 1);
                parts.remove(i);
                parts.remove(i - 1);
                parts.add(i - 1, String.valueOf(result));
                i -= 2;
            }
        }
        for (int i = 0; i < parts.size(); i++) {
            if (parts.get(i).equals("+")) {
                double result = Double.parseDouble(parts.get(i - 1)) + Double.parseDouble(parts.get(i + 1));
                parts.remove(i + 1);
                parts.remove(i);
                parts.remove(i - 1);
                parts.add(i - 1, String.valueOf(result));
                i -= 2;
            } else if (parts.get(i).equals("-")) {
                double result = Double.parseDouble(parts.get(i - 1)) - Double.parseDouble(parts.get(i + 1));
                parts.remove(i + 1);
                parts.remove(i);
                parts.remove(i - 1);
                parts.add(i - 1, String.valueOf(result));
                i -= 2;
            }
        }
        return parts.getFirst();
    }
}
