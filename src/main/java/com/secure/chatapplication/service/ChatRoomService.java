package com.secure.chatapplication.service;


import com.secure.chatapplication.dto.ChatRoomDto;
import com.secure.chatapplication.entity.ChatroomEntity;
import com.secure.chatapplication.entity.UserEntity;
import com.secure.chatapplication.exceptions.ApiGenericException;
import com.secure.chatapplication.exceptions.ResourceNotFoundException;
import com.secure.chatapplication.repository.ChatRoomRepository;
import com.secure.chatapplication.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.lang.module.ResolutionException;
import java.util.Optional;
import java.util.List;

@Service
public class ChatRoomService {
    @Autowired
    private ChatRoomRepository chatRoomRepo;

    @Autowired
    private ModelMapper modelmapper;

    @Autowired
    private UserRepository userrepo;

    // ensure canonical ordering for pair (smaller id in user1Id)
    public ChatRoomDto getOrCreateChatRoom(Long a, Long b)
    {
        if(a == null || b == null)
        {
            throw new IllegalArgumentException("user ids required");
        }

        Long user1id=a;
        Long user2id=b;

        UserEntity user1 = userrepo.findById(a).orElseThrow(()-> new ResourceNotFoundException("user","userid",""+user1id));
        UserEntity user2 = userrepo.findById(b).orElseThrow(()-> new ResourceNotFoundException("user","userid",""+user2id));

        Long A=a;
        Long B=b;

        a = Math.min(A,B);
        b = Math.max(A,B);

        Optional<ChatroomEntity> chatroomindb = chatRoomRepo.findByUser1IdAndUser2Id(a,b);

        if(chatroomindb.isPresent())
        {
            return modelmapper.map(chatroomindb.get(),ChatRoomDto.class);
        }

        ChatroomEntity room = new ChatroomEntity();
        room.setUser1Id(a);
        room.setUser2Id(b);

        //test
        System.out.println("chatroomid while creating the new chatroomentityis = "+room.getId()+"  .....................................................................................................................");

        ChatroomEntity chatroomentity = chatRoomRepo.save(room);

        //test
        System.out.println("chatroomid after saving is = "+chatroomentity.getId()+"  .....................................................................................................................");

        Optional<ChatroomEntity> optionalchatentity = chatRoomRepo.findById(room.getId());
        ChatroomEntity chatentity = optionalchatentity.get();

        //test
        System.out.println("chatroomid after saving and getting using the chatroomid = "+chatentity.getId()+"  .....................................................................................................................");


        ChatRoomDto chatroomdto = modelmapper.map(chatroomentity,ChatRoomDto.class);
        chatroomdto.setId(chatroomentity.getId());
        return chatroomdto;
    }

    public ChatroomEntity getChatRoomwithusers(Long a, Long b) {
        if (a == null || b == null) {
            throw new IllegalArgumentException("user ids required");
        }
        Long user1id=a;
        Long user2id=b;

        UserEntity user1 = userrepo.findById(a).orElseThrow(()-> new ResourceNotFoundException("user","userid",""+user1id));
        UserEntity user2 = userrepo.findById(b).orElseThrow(()-> new ResourceNotFoundException("user","userid",""+user2id));

        Long A = a;
        Long B = b;

        a = Math.min(A, B);
        b = Math.max(A, B);

        ChatroomEntity chatroomindb = chatRoomRepo
                .findByUser1IdAndUser2Id(a, b).orElseThrow(()-> new ApiGenericException("there is no chatroom between the users"));

        return  chatroomindb;
    }

    public Optional<ChatroomEntity> findById(Long id)
    {
        return chatRoomRepo.findById(id);
    }

    public Optional<ChatroomEntity> findByUserId(Long id)
    {
        return chatRoomRepo.findByUser1Id(id);
    }

    public List<ChatroomEntity> findAllForUser(Long userId)
    {
        return chatRoomRepo.findByUser1IdOrUser2Id(userId, userId);
    }

    public List<ChatRoomDto> getAllChatRooms()
    {
        List<ChatroomEntity> allchatroomentity= chatRoomRepo.findAll();

        chatRoomRepo.findAll().forEach(System.out::println);


        List<ChatRoomDto> allchatroomdtos = allchatroomentity.stream()
                .map(individualChatroomentity -> modelmapper.map(individualChatroomentity , ChatRoomDto.class))
                .toList();


        return allchatroomdtos;
    }
}

