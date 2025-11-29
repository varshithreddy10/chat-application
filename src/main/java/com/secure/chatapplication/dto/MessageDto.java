package com.secure.chatapplication.dto;

import lombok.*;
import java.time.Instant;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @ToString
public class MessageDto
{
    private Long id;
    private Long senderId;
    private Long receiverId;
    private String content;
    private Instant timestamp;
}
