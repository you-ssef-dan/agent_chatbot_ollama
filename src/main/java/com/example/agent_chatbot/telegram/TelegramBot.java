package com.example.agent_chatbot.telegram;

import com.example.agent_chatbot.agents.OllamaAgent;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.api.methods.ActionType;
import org.telegram.telegrambots.meta.api.methods.send.SendChatAction;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

@Component
public class TelegramBot extends TelegramLongPollingBot {
    @Value("${telegram.api.key}")
    private String telegramBotToken;
    private OllamaAgent ollamaAgent;

    public TelegramBot(OllamaAgent ollamaAgent) {
        this.ollamaAgent = ollamaAgent;
    }

    @PostConstruct
    public void registerTelegramBot(){
        try {
            TelegramBotsApi botsApi = new TelegramBotsApi(DefaultBotSession.class);
            botsApi.registerBot(this);
        } catch (TelegramApiException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void onUpdateReceived(Update telegramQuery) {
        try {
            if (!telegramQuery.hasMessage()) return;
            String textMessage = telegramQuery.getMessage().getText();
            Long chatId = telegramQuery.getMessage().getChatId();
            sendTypingQuestion(chatId);
            String answer = ollamaAgent.askAgent(textMessage);

            sendTextMessage(chatId, answer);
        } catch (TelegramApiException e) {
            throw new RuntimeException(e);
        }

    }

    private void sendTextMessage(Long chatId, String answer) throws TelegramApiException {
        SendMessage sendMessage = new SendMessage(String.valueOf(chatId), answer);
        execute(sendMessage);
    }

    private void sendTypingQuestion(Long chatId) throws TelegramApiException {
        SendChatAction sendChatAction = new SendChatAction();
        sendChatAction.setChatId(String.valueOf(chatId));
        sendChatAction.setAction(ActionType.TYPING);
        execute(sendChatAction);
    }

    @Override
    public String getBotUsername() {
        return "AgentChatBot";
    }

    @Override
    public String getBotToken() {
        return telegramBotToken;
    }
}
