package io.github.shogeo.firstproject;

import java.util.Scanner;

public class Main {
    void main() {
        Scanner scanner = new Scanner(System.in);
        IO.println("Welcome to the calculator!");
        while (true) {
            IO.println("Please enter your task or \"exit\": ");
            String task = scanner.nextLine();

            if (task.equals("exit")) {
                break;
            }

            IO.println("Answer: " + Calculator.calculate(task));
        }
    }
}