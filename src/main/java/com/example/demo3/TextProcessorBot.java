package ru.university.textbot;

import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.longpolling.util.LongPollingSingleThreadUpdateConsumer;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;
import ru.university.textbot.config.BotConfig;
import ru.university.textbot.processor.TextProcessor;

public class TextProcessorBot implements LongPollingSingleThreadUpdateConsumer {
    private final TelegramClient telegramClient;
    private final TextProcessor obr;

    public TextProcessorBot(String botToken) {
        telegramClient = new OkHttpTelegramClient(botToken);
        obr = new TextProcessor();
    }

    @Override
    public void consume(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            String userMessageText = update.getMessage().getText();
            long chatId = update.getMessage().getChatId();

            String answerText;
            if (userMessageText.equals("/start")) {
                answerText = "Привет! Я бот-генератор аббревиатур. Просто напиши мне что-нибудь.";
            } else if (userMessageText.equals("/help")) {
                answerText = "Я создаю аббревиатуру из первых букв каждого слова. Например: 'Объектно Ориентированное Программирование' → 'ООП'";
            } else {
                String abbr = obr.sdelat_abbrev(userMessageText);
                answerText = "Аббревиатура: " + abbr;
            }

            SendMessage reply = SendMessage
                    .builder()
                    .chatId(chatId)
                    .text(answerText)
                    .build();

            try {
                telegramClient.execute(reply);
            } catch (TelegramApiException e) {
                System.err.println("Ошибка: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
}