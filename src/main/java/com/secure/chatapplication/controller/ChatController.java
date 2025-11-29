package com.secure.chatapplication.controller;


import com.secure.chatapplication.dto.ChatRoomDto;
import com.secure.chatapplication.dto.MessageDto;
import com.secure.chatapplication.dto.SendMessageRequest;
import com.secure.chatapplication.entity.ChatroomEntity;
import com.secure.chatapplication.entity.MessageEntity;
import com.secure.chatapplication.entity.UserEntity;
import com.secure.chatapplication.exceptions.ApiGenericException;
import com.secure.chatapplication.exceptions.ResourceNotFoundException;
import com.secure.chatapplication.repository.UserRepository;
import com.secure.chatapplication.service.ChatRoomService;
import com.secure.chatapplication.service.MessageService;
import com.secure.chatapplication.service.UserService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import jakarta.validation.Valid;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/chat")
public class ChatController
{

    @Autowired
    private UserService userService;

    @Autowired
    private ChatRoomService chatRoomService;

    @Autowired
    private MessageService messageService;

    @Autowired
    private UserRepository userrepo;

    @Autowired
    ModelMapper modelmapper;

    // create or get chatroom by sender/receiver
    @PostMapping("/creatingchatroom")
    public ResponseEntity<ChatRoomDto> getOrCreateRoom(@RequestParam Long currentuserid, @RequestParam Long otherpersonuserid)
    {


        ChatRoomDto chatroomdto = chatRoomService.getOrCreateChatRoom(currentuserid,otherpersonuserid);



        return new ResponseEntity<>(chatroomdto , HttpStatus.CREATED);
    }

    /*@PostMapping("/room")
    public ResponseEntity<ChatRoomDto> getOraCreateRoom(@RequestParam Long loginuser, @RequestParam Long otheruser)
    {
        UserEntity user = userrepo.findById(otheruser)
                                  .orElseThrow(new ResourceNotFoundException("other user not found with the id"+otheruser));

        ChatroomEntity chatroomentity = chatRoomService.getOrCreateChatRoom(loginuser,otheruser);

        ChatRoomDto chatroomdto = modelmapper.map(chatroomentity,ChatRoomDto.class);

        return new ResponseEntity<>(chatroomdto , HttpStatus.CREATED);
    }*/

    // list chatrooms for a user
    @GetMapping("/getroomsofuser/{userId}")
    public List<ChatRoomDto> getRoomsForUser(@PathVariable Long userId)
    {
        List<ChatroomEntity> allchatrooms = chatRoomService.findAllForUser(userId);

        List<ChatRoomDto> allchatdtos = allchatrooms.stream()
                .map(individualchatroomentity -> modelmapper.map(individualchatroomentity , ChatRoomDto.class))
                .toList();


        return allchatdtos;

    }

    // send message (REST)
    @PostMapping("/sendmessage")
    public ResponseEntity<MessageDto> sendMessage(@Valid @RequestBody SendMessageRequest req)
    {

        // validate users exist
        UserEntity senderOpt = userService.findById(req.getSenderId())
                .orElseThrow( () -> new ResourceNotFoundException("sender","senderid",""+req.getSenderId()));


        UserEntity receiverOpt = userService.findById(req.getReceiverId())
                .orElseThrow( () -> new ResourceNotFoundException("reciever","recieverid",""+req.getReceiverId()));


        ChatroomEntity createdchatroom = chatRoomService.getChatRoomwithusers(req.getSenderId(), req.getReceiverId());

        MessageEntity saved = messageService.saveMessage(createdchatroom, req.getSenderId(), req.getReceiverId(), req.getContent());

        MessageDto messagedto = modelmapper.map(saved , MessageDto.class);

        return new ResponseEntity<>(messagedto , HttpStatus.CREATED);
    }

    /*// get messages in chatroom
    @GetMapping("/messages/{roomId}")
    public ResponseEntity<List<MessageDto>> getMessages(@PathVariable Long roomId)
    {
        var maybe = chatRoomService.findById(roomId);
        if(maybe.isEmpty()) return ResponseEntity.notFound().build();
        List<MessageEntity> msgs = messageService.findByChatRoom(maybe.get());
        List<MessageDto> dto = msgs.stream()
                .map(m -> new MessageDto(m.getId(), m.getSenderId(), m.getReceiverId(), m.getContent(), m.getTimestamp()))
                .collect(Collectors.toList());
        return ResponseEntity.ok(dto);
    }*/

    // get messages in chatroom
    @GetMapping("/get/messages/usingroomid/{roomId}")
    public ResponseEntity<List<MessageDto>> getMessages(@PathVariable Long roomId)
    {
        ChatroomEntity isroompresent = chatRoomService.findById(roomId).orElseThrow();

        List<MessageEntity> allmessageentity = messageService.findByChatRoom(isroompresent);

        List<MessageDto> allmessagedtos = allmessageentity.stream()
                .map(indivudialmessageentity -> modelmapper.map(indivudialmessageentity , MessageDto.class))
                .toList();

        return new ResponseEntity<>(allmessagedtos , HttpStatus.FOUND);
    }

    @GetMapping("/getall/chatrooms")
    public ResponseEntity<List<ChatRoomDto>> getallChatrooms()
    {
        List<ChatRoomDto> allchatrooms = chatRoomService.getAllChatRooms();
        return new ResponseEntity<>(allchatrooms , HttpStatus.FOUND);
    }

}
