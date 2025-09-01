package ru.netology;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PasswordChecker checker = new PasswordChecker();

        try {
            System.out.print("Введите мин. длину пароля: ");
            int minLength = Integer.parseInt(scanner.nextLine());
            checker.setMinLength(minLength);

            System.out.print("Введите макс. допустимое количество повторений символа подряд: ");
            int maxRepeats = Integer.parseInt(scanner.nextLine());
            checker.setMaxRepeats(maxRepeats);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка настроек: " + e.getMessage());
            System.out.println("Программа завершена");
            return;
        }

        while (true) {
            System.out.print("\nВведите пароль или end: ");
            String password = scanner.nextLine();

            if ("end".equalsIgnoreCase(password)) {
                System.out.println("\nПрограмма завершена");
                break;
            }

            try {
                boolean result = checker.verify(password);
                if (result) {
                    System.out.println("Подходит!");
                } else {
                    System.out.println("Не подходит!");
                }
            } catch (IllegalStateException e) {
                System.out.println("Ошибка: " + e.getMessage());
                break;
            }
        }

    }
}
