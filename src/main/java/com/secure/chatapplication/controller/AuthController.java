package com.secure.chatapplication.controller;


import com.secure.chatapplication.dto.AuthRequestDto;
import com.secure.chatapplication.dto.AuthResponseDto;
import com.secure.chatapplication.dto.LoginRequestDto;
import com.secure.chatapplication.entity.UserEntity;
import com.secure.chatapplication.service.UserService;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController
{

    @Autowired
    private UserService userService;

    @Autowired
    private ModelMapper modelmapper;

    @PostMapping("/register")
    public ResponseEntity<AuthResponseDto> register(@Valid @RequestBody AuthRequestDto authreq)
    {
        UserEntity userentity = userService.registerUser(authreq);
        AuthResponseDto authresponse = modelmapper.map(userentity,AuthResponseDto.class);
        return new ResponseEntity<>(authresponse , HttpStatus.CREATED);


    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDto> login(@Valid @RequestBody LoginRequestDto loginreq)
    {
         UserEntity UserEntityfromdb = userService.userLogin(loginreq);

         UserEntity userentity = UserEntityfromdb;
         AuthResponseDto authresponse = modelmapper.map(userentity , AuthResponseDto.class);
         return new ResponseEntity<>(authresponse, HttpStatus.ACCEPTED);
    }

}

