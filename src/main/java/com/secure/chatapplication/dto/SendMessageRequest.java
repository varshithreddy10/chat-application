package com.secure.chatapplication.dto;

import lombok.*;
import jakarta.validation.constraints.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class SendMessageRequest
{
    @NotNull private Long senderId;
    @NotNull private Long receiverId;
    @NotBlank private String content;
}

