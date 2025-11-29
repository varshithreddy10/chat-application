package com.secure.chatapplication.dto;


import lombok.*;
import jakarta.validation.constraints.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class AuthRequestDto
{
    @NotBlank
    private String phoneNumber;

    @NotBlank
    private String password;

    private String username; // optional for register
}
