package org.example;
import java.util.Random;
import java.util.Scanner;

public class GuessGame {

    private static final Scanner scanner = new Scanner(System.in);
    private static final Random random = new Random();

    public static void main(String[] args) {
        startGame();
    }

    public static void startGame() {
        System.out.println("Приятно видеть тебя в игре 'Угадай число'!");

        while (true) {
            playRound();

            System.out.print("Давай поиграй  ещё раз? (y/n): ");
            String answer = scanner.next();

            if (!answer.equalsIgnoreCase("y")) {
                System.out.println("Спасибо за игру! До встречи!");
                break;
            }
        }
    }


    public static void playRound() {
        int max = 100;
        int secret = random.nextInt(max) + 1;
        int attempts = 0;

        System.out.println("Я загадал число от 1 до " + max + ". Попробуйте угадать!");

        while (true) {
            System.out.print("Введите число: ");
            int userNumber = readInt();
            attempts++;

            if (userNumber > secret) {
                System.out.println("Слишком большое!");
            } else if (userNumber < secret) {
                System.out.println("Слишком маленькое!");
            } else {
                System.out.println("Вы угадали! ");
                System.out.println("Количество попыток: " + attempts);
                break;
            }
        }
    }

    public static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.next());
            } catch (NumberFormatException e) {
                System.out.print("Ошибка ввода. Введите число: ");
            }
        }
    }
}
