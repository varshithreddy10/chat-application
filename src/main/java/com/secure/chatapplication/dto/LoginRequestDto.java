package com.secure.chatapplication.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class LoginRequestDto
{
    @NotBlank
    private String phoneNumber;

    @NotBlank
    private String password;
}
