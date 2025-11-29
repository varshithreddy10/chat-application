package com.secure.chatapplication.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.Instant;

@Entity
@Table(name = "message")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @ToString
public class MessageEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private Long senderId;

    @Column(nullable=false)
    private Long receiverId;

    @Column(nullable=false, columnDefinition = "TEXT")
    private String content;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="chat_room_id", nullable=false)
    private ChatroomEntity chatRoom;

    @Column(nullable=false)
    private Instant timestamp;
}

