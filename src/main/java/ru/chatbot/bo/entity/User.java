package ru.chatbot.bo.entity;

//import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;
import ru.chatbot.bo.type.StateType;
import java.time.LocalDateTime;

/**
 * Метаинфа о пользователе и действиях
 */
@Data
//@Entity
@Builder
//@Table(name = "users")
@AllArgsConstructor
//@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class User {
//
//    @Id
//    @Column(name = "id")
//    Long id;
//
//    @Column(name = "username")
//    String username;
//
//    @Column(name = "first_name")
//    String firstName;
//
//    @Column(name = "last_name")
//    String lastName;
//
//    @Column(name = "registered_at")
//    LocalDateTime registeredAt;
//
//    /**
//     * дата предупреждения пользователя о правах и
//     * законах
//     */
//    @Column(name = "alert_at")
//    LocalDateTime alertAt;
//
//    /**
//     * ожидание действия от пользователя
//     */
//    @Column(name = "state_type")
//    @Enumerated(EnumType.STRING)
//    StateType stateType;
//
//    /**
//     * Id текущего/редактируемого канала
//     */
//    @Column(name = "channel_edit_id")
//    Long channelEditId;

}
