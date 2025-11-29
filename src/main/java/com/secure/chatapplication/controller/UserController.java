package com.secure.chatapplication.controller;


import com.secure.chatapplication.dto.UserDTO;
import com.secure.chatapplication.entity.UserEntity;
import com.secure.chatapplication.exceptions.ResourceNotFoundException;
import com.secure.chatapplication.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
public class UserController
{
    @Autowired
    private UserService userService;

    @GetMapping("/search")
    public List<UserDTO> search(@RequestParam("q") String q)
    {
        return userService.search(q);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserEntity> getUser(@PathVariable Long id)
    {
        UserEntity userentity = userService.findById(id)
                .orElseThrow(()->new ResourceNotFoundException("user","userid","+id"));

        return new ResponseEntity<>(userentity , HttpStatus.FOUND);
    }

    @GetMapping("/test")
    public String test()
    {
        String message = "test successful and application working";
        return message;
    }

    @GetMapping("/getallusers")
    public ResponseEntity<List<UserDTO>> getAllUsers()
    {
        List<UserDTO> allusers = userService.getAllUsers();

        return new ResponseEntity<>(allusers , HttpStatus.FOUND);
    }
}

