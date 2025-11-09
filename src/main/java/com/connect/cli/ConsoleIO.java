package com.connect.cli;

import java.util.Scanner;

/**
 * Abstracción de entrada/salida de consola.
 * Aplica SRP: única responsabilidad de manejar I/O de consola.
 * Permite testing sin depender de System.in/out directamente.
 */
public class ConsoleIO {
    private final Scanner scanner;
    private final boolean interactive;

    public ConsoleIO() {
        this.scanner = new Scanner(System.in);
        this.interactive = true;
    }

    public ConsoleIO(Scanner scanner) {
        this.scanner = scanner;
        this.interactive = false;
    }

    public void print(String message) {
        System.out.print(message);
    }

    public void println(String message) {
        System.out.println(message);
    }

    public void println() {
        System.out.println();
    }

    public void printError(String message) {
        System.err.println("ERROR: " + message);
    }

    public String readLine() {
        if (interactive) {
            System.out.print("> ");
        }
        return scanner.nextLine();
    }

    public String readLine(String prompt) {
        print(prompt);
        return scanner.nextLine();
    }

    public boolean confirm(String message) {
        print(message + " (s/n): ");
        String response = scanner.nextLine().trim().toLowerCase();
        return response.equals("s") || response.equals("si") || response.equals("y") || response.equals("yes");
    }

    public int readInt(String prompt) {
        while (true) {
            try {
                String input = readLine(prompt);
                return Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                printError("Por favor ingrese un número válido.");
            }
        }
    }

    public void close() {
        scanner.close();
    }
}

