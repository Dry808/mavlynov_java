package ru.qatask;

import java.util.Scanner;

public class Calculator {
    public static void calculate() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите a: ");
        int a = scanner.nextInt();

        System.out.print("Введите b: ");
        int b = scanner.nextInt();

        System.out.println("Результат сравнения: " + сompareNumbers(a, b)); // сравнение
        System.out.println("Результат сложения: " + (a + b));
        System.out.println("Результат вычитания: " + (a - b));
        System.out.println("Результат деления: " + divideNumbers(a, b));
        System.out.println("Результат умножения: " + a * b);
    }

    private static String сompareNumbers(int a, int b) {
        if (a > b) {
            return a + ">" + b;
        } else if (a < b) {
            return a + "<" + b;
        } else {
            return a + "=" + b;
        }
    }

    private static String divideNumbers(double a, double b) {
        if (b != 0) {
            return String.valueOf(a/b);
        } else {
            return "Ошибка: деление на ноль!";
        }

    }
}