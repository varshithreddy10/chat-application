package com.secure.chatapplication.repository;



import com.secure.chatapplication.entity.ChatroomEntity;
import com.secure.chatapplication.entity.MessageEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MessageRepository extends JpaRepository<MessageEntity, Long> {
    List<MessageEntity> findByChatRoomOrderByTimestampAsc(ChatroomEntity chatRoom);
}
