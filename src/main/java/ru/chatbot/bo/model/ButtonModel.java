package ru.chatbot.bo.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ru.chatbot.bo.dto.CallBackDataDto;

@Data
@Builder
@AllArgsConstructor(staticName = "of")
@NoArgsConstructor
public class ButtonModel {

	CallBackDataDto callBackDataDto;
	String url;

	public static ButtonModel of(CallBackDataDto callBackDataDto) {
		return ButtonModel.builder()
				.callBackDataDto(callBackDataDto)
				.build();
	}
}
