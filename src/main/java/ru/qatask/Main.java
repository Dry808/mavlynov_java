package ru.qatask;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("ВЫБЕРИТЕ ПРОГРАММУ");
            System.out.println("1 - Калькулятор/Сравнение чисел");
            System.out.println("2 - Сравнение строк");
            System.out.println("3 - Найти четные числа из массива");
            System.out.println("0 - Выход");


            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    Calculator.calculate();
                    break;
                case 2:
                    StringCompare.compareString();
                    break;
                case 3:
                    FindEvenNum.EvenNumbers();
                    break;
                case 0:
                    System.out.println("Программа завершена.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Такой программы нет");
            }
        }
    }
}