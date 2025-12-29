package io.github.shogeo.firstproject;

import java.util.ArrayList;
import java.util.Arrays;

public class Calculator {
    public static String calculate(String task) {

        ArrayList<String> tokens = new ArrayList<>(Arrays.asList(task.split(" ")));

        int closeIndex;
        int openIndex = -1;

        for (int i = 0; i < tokens.size(); i++) {
            if (tokens.get(i).equals(")")) {
                closeIndex = i;
                for (int j = i; j >= 0; j--) {
                    if (tokens.get(j).equals("(")) {
                        openIndex = j;
                        break;
                    }
                }

                String subProblem = String.join(" ", tokens.subList(openIndex + 1, closeIndex));
                String result = calculate(subProblem);

                tokens.subList(openIndex, closeIndex + 1).clear();
                tokens.add(openIndex, result);

                return calculate(String.join(" ", tokens));
            }
        }

        processOperators(tokens, "^");
        processOperators(tokens, "*", "/");
        processOperators(tokens, "+", "-");

        return tokens.getFirst();
    }

    private static void replaceOldParts(ArrayList<String> tokens, int i, double result) {
        tokens.remove(i + 1);
        tokens.remove(i);
        tokens.remove(i - 1);
        tokens.add(i - 1, String.valueOf(result));
    }

    private static void processBinaryOperation(ArrayList<String> tokens, int i, String operator) {
        double left = Double.parseDouble(tokens.get(i - 1));
        double right = Double.parseDouble(tokens.get(i + 1));
        double result = switch (operator) {
            case "^" -> Math.pow(left, right);
            case "*" -> left * right;
            case "/" -> left / right;
            case "+" -> left + right;
            case "-" -> left - right;
            default -> 0;
        };
        replaceOldParts(tokens, i, result);
    }

    private static void processOperators(ArrayList<String> parts, String... operators) {
        for (int i = 0; i < parts.size(); i++) {
            for (String operator : operators) {
                if (parts.get(i).equals(operator)) {
                    processBinaryOperation(parts, i, operator);
                    i -= 2;
                    break;
                }
            }
        }
    }
}
