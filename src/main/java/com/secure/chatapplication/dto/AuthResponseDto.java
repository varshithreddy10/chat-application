package com.secure.chatapplication.dto;

import lombok.*;
 @NoArgsConstructor
 @AllArgsConstructor
 @Data
public class AuthResponseDto
 {
    private Long userId;
    private String username;
    private String phoneNumber;
}
