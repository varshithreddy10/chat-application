package com.secure.chatapplication.service;


import com.secure.chatapplication.entity.ChatroomEntity;
import com.secure.chatapplication.entity.MessageEntity;
import com.secure.chatapplication.repository.MessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class MessageService {
    @Autowired private MessageRepository messageRepo;

    public MessageEntity saveMessage(ChatroomEntity room, Long senderId, Long receiverId, String content)
    {
        MessageEntity messageentity = new MessageEntity();
        messageentity.setChatRoom(room);
        messageentity.setSenderId(senderId);
        messageentity.setReceiverId(receiverId);
        messageentity.setContent(content);
        messageentity.setTimestamp(Instant.now());
        return messageRepo.save(messageentity);
    }

    public List<MessageEntity> findByChatRoom(ChatroomEntity chatRoom)
    {
        return messageRepo.findByChatRoomOrderByTimestampAsc(chatRoom);
    }
}

