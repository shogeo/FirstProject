package io.github.shogeo.firstproject;

import java.util.Scanner;

public class Main {
    void main() {
        Scanner scanner = new Scanner(System.in);
        IO.println("Welcome to the calculator!");
        while (true) {
            IO.println("Please enter your problem or \"exit\": ");
            String problem = scanner.nextLine();

            if (problem.equals("exit")) {
                break;
            }

            IO.println("Answer: " + Calculator.calculate(problem));
        }
    }
}