package ru;

import java.util.Scanner;

public class Exception2 {

    public void exceptionDemo() {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter an integer: ");

        String intString = scanner.next();

        try {

            int i = Integer.parseInt(intString);

            System.out.println("Result: " + 2 / i);

        } catch (NumberFormatException e) {

            System.out.println("Ошибка: введено не целое число!");

        } catch (ArithmeticException e) {

            System.out.println("Ошибка: деление на ноль!");

        }
    }
}
