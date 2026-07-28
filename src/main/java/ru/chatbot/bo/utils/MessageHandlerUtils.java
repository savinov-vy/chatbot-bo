package ru.chatbot.bo.utils;

import ru.chatbot.bo.handler.MessageHandler;
import ru.chatbot.bo.type.StateType;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MessageHandlerUtils {
	public static Map<StateType, MessageHandler> getHandlerByTypeMap(List<MessageHandler> handlerMessageHandlers) {
		return handlerMessageHandlers.stream()
				.collect(Collectors.toMap(
						MessageHandler::getHandlerType,
						handlerMessageHandler -> handlerMessageHandler
				));
	}
}
