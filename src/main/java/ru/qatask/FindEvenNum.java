package ru.qatask;

import java.util.Arrays;

public class FindEvenNum {
    public static void EvenNumbers() {
        int[] num = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        System.out.println("Четные числа в массиве " + Arrays.toString(num) + " :");
        for (int number : num) {
            if (number % 2 == 0) {
                System.out.print(number + " ");
            }
        }
    }
}
