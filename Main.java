package org.suitt.pcci.it.ap.practicym_1_5;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        String input = inputValidString();

        while (true) {
            System.out.println("\nОберіть дію:");
            System.out.println("1 - Перевернути всю строку повністю");
            System.out.println("2 - Перевернути кожне слово окремо (порядок слів не змінюється)");
            System.out.print("Ваш вибір: ");

            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                System.out.println("Результат: " + reverseFullString(input));
                break;
            } else if (choice.equals("2")) {
                System.out.println("Результат: " + reverseEachWord(input));
                break;
            } else {
                System.out.println("Помилка: введіть 1 або 2.");
            }
        }
    }

    public static String inputValidString() {
        while (true) {
            System.out.print("Введіть строку (мінімум 2 слова, кожне від 3 символів): ");
            String line = scanner.nextLine().trim();

            if (line.isEmpty()) {
                System.out.println("Помилка: строка не може бути порожньою.");
                continue;
            }

            String[] words = line.split("\\s+");

            if (words.length < 2) {
                System.out.println("Помилка: строка має містити хоча б 2 слова.");
                continue;
            }

            boolean allWordsValid = true;
            for (String word : words) {
                if (word.length() < 3) {
                    allWordsValid = false;
                    break;
                }
            }

            if (!allWordsValid) {
                System.out.println("Помилка: кожне слово має складатися мінімум з 3 символів.");
                continue;
            }

            return line;
        }
    }

    public static String reverseFullString(String str) {
        StringBuilder result = new StringBuilder();
        for (int i = str.length() - 1; i >= 0; i--) {
            result.append(str.charAt(i));
        }
        return result.toString();
    }

    public static String reverseEachWord(String str) {
        String[] words = str.split("\\s+");
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            result.append(reverseFullString(words[i]));
            if (i < words.length - 1) {
                result.append(" ");
            }
        }

        return result.toString();
    }
}