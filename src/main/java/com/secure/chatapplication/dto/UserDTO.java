package com.secure.chatapplication.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @ToString
public class UserDTO {
    private Long id;
    private String phoneNumber;
    private String username;
}
