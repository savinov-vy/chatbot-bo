package ru.chatbot.bo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ru.chatbot.bo.type.StateType;

@Data
@Builder
@AllArgsConstructor(staticName = "of")
@NoArgsConstructor
public class CallBackDataDto {

	StateType action;

	Long itemId;

	public static CallBackDataDto of(StateType action) {
		return CallBackDataDto.builder()
				.action(action)
				.build();
	}
}
