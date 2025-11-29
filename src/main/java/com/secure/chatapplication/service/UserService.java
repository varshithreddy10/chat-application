package com.secure.chatapplication.service;


import com.secure.chatapplication.dto.AuthRequestDto;
import com.secure.chatapplication.dto.LoginRequestDto;
import com.secure.chatapplication.dto.UserDTO;
import com.secure.chatapplication.entity.UserEntity;
import com.secure.chatapplication.exceptions.ResourceNotFoundException;
import com.secure.chatapplication.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService
{
    @Autowired
    private UserRepository userRepo;

    @Autowired
    private ModelMapper modelmapper;



    public UserEntity registerUser(AuthRequestDto authreq)
    {
        UserEntity u = new UserEntity();
        u.setPhoneNumber(authreq.getPhoneNumber());
        u.setUsername(authreq.getUsername());
        u.setPassword(authreq.getPassword());
        return userRepo.save(u);
    }

    public UserEntity userLogin(LoginRequestDto loginreq)
    {
        UserEntity userindb = userRepo.findByPhoneNumber(loginreq.getPhoneNumber())
                .orElseThrow(()-> new ResourceNotFoundException("user","phno",""+loginreq.getPhoneNumber()));

        return userindb;
    }

    public Optional<UserEntity> findById(Long id)
    {
        return userRepo.findById(id);
    }

    public List<UserDTO> search(String q){
        List<UserEntity> list = userRepo.findByPhoneNumberContainingOrUsernameContaining(q,q);
        return list.stream().map(u -> new UserDTO(u.getId(), u.getPhoneNumber(), u.getUsername())).collect(Collectors.toList());
    }

    public List<UserDTO> getAllUsers()
    {
        List<UserEntity> allusers = userRepo.findAll();
        List<UserDTO> alluserdtos = allusers.stream()
                .map(inddividualuserentity -> modelmapper.map(inddividualuserentity , UserDTO.class))
                .toList();

        return alluserdtos;
    }
}

