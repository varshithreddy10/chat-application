package com.secure.chatapplication.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "chat_room", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"user1_id", "user2_id"})
})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @ToString
public class ChatroomEntity
{
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // store smaller id in user1_id to make pair unique irrespective order
    @Column(name = "user1_id", nullable = false)
    private Long user1Id;

    @Column(name = "user2_id", nullable = false)
    private Long user2Id;
}