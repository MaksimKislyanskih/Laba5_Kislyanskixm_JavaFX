package ru.university.textbot;

import org.telegram.telegrambots.longpolling.TelegramBotsLongPollingApplication;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import ru.university.textbot.config.BotConfig;

import java.util.Scanner;

public class TextBotApplication {
    public static void main(String[] args) {

        try {
            TextProcessorBot quizBot = new TextProcessorBot(BotConfig.BOT_TOKEN);

            TelegramBotsLongPollingApplication botsApplication =
                    new TelegramBotsLongPollingApplication();

            botsApplication.registerBot(BotConfig.BOT_TOKEN, quizBot);

            System.out.println("Бот успешно запущен!");
            System.out.println("Имя бота: @" + BotConfig.BOT_USERNAME);
            System.out.println("Ожидание сообщений...");
            System.out.println("Для остановки введите stop");

            Scanner scanner = new Scanner(System.in);
            while (!scanner.nextLine().equalsIgnoreCase("stop")) {
                System.out.println("Бот продолжает работу...");
            }
            System.out.println("Завершение работы.");

        } catch (TelegramApiException e) {
            System.err.println("Ошибка Telegram API: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("Ошибка: " + e.getMessage());
            e.printStackTrace();
        }
    }
}