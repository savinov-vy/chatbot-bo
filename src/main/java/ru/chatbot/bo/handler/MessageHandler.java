package ru.chatbot.bo.handler;

import org.telegram.telegrambots.meta.api.objects.Update;
import ru.chatbot.bo.entity.User;
import ru.chatbot.bo.type.StateType;

public abstract class MessageHandler {

	public abstract void execute(Update update, User currentUser);

	public abstract StateType getHandlerType();

}
